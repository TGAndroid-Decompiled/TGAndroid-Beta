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
public final class et9 implements mhe, zde {
    public static Paint X;
    public final AtomicReference H;
    public jn I;
    public final ad6 J;
    public ad6 K;
    public qh6 L;
    public hd6 M;
    public vm9 N;
    public boolean O;
    public pxa P;
    public CharacterStyle Q;
    public int R;
    public int S;
    public nn T;
    public es9 U;
    public final RectF V;
    public View W;
    public final ft9 a;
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

    public et9(ft9 ft9Var, CharSequence charSequence, int i, Layout.Alignment alignment, float f) {
        boolean z;
        float f2;
        ct9[] ct9VarArr;
        int i2;
        int i3;
        int i4;
        float f3;
        ct9[] ct9VarArr2;
        es9[] es9VarArr;
        SpannableStringBuilder spannableStringBuilder;
        boolean z2;
        Class<nn> cls;
        int i5;
        kz3[] kz3VarArr;
        ct9[] ct9VarArr3;
        this.x = new ArrayList();
        this.y = new Stack();
        this.H = new AtomicReference();
        this.V = new RectF();
        this.a = ft9Var;
        TextPaint textPaint = ft9Var.w;
        Paint.FontMetricsInt fontMetricsInt = textPaint.getFontMetricsInt();
        boolean z3 = true;
        boolean z4 = false;
        if (charSequence instanceof Spanned) {
            for (ct9 ct9Var : (ct9[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ct9.class)) {
                int i6 = ct9Var.b & 15;
                if (i6 >= 1 && i6 <= 6) {
                    TextPaint textPaint2 = new TextPaint(textPaint);
                    ct9Var.a(textPaint2);
                    fontMetricsInt = textPaint2.getFontMetricsInt();
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (z) {
            f2 = 0.85f;
        } else {
            f2 = 1.0f;
        }
        CharSequence n = nz3.n(charSequence, fontMetricsInt, false, null, 0, f2, 0);
        if (n instanceof Spanned) {
            Spanned spanned = (Spanned) n;
            Class<nn> cls2 = nn.class;
            if (((nn[]) spanned.getSpans(0, spanned.length(), cls2)).length != 0 || ((kz3[]) spanned.getSpans(0, spanned.length(), kz3.class)).length != 0 || ((es9[]) spanned.getSpans(0, spanned.length(), es9.class)).length != 0) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(n);
                for (nn nnVar : (nn[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), cls2)) {
                    nnVar.setPreserveFontMetrics(true);
                }
                for (kz3 kz3Var : (kz3[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), kz3.class)) {
                    kz3Var.e = true;
                }
                for (es9 es9Var : (es9[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), es9.class)) {
                    if (es9Var.a.a.s > 0) {
                        es9Var.e = true;
                    }
                }
                int i7 = 0;
                while (true) {
                    if (i7 < spannableStringBuilder2.length()) {
                        int indexOf = TextUtils.indexOf((CharSequence) spannableStringBuilder2, '\n', i7);
                        if (indexOf >= 0) {
                            z2 = z3;
                        } else {
                            z2 = z4;
                        }
                        indexOf = z2 ? indexOf : spannableStringBuilder2.length();
                        qe0 s = s(spannableStringBuilder2, i7, indexOf, textPaint);
                        int i8 = s.b;
                        if (i8 > 0 && s.a * 100 >= i8 * 70 && (i5 = s.c) > 0) {
                            nn[] nnVarArr = (nn[]) spannableStringBuilder2.getSpans(i7, indexOf, cls2);
                            int length = nnVarArr.length;
                            int i9 = 0;
                            while (i9 < length) {
                                nn nnVar2 = nnVarArr[i9];
                                Class<nn> cls3 = cls2;
                                int spanStart = spannableStringBuilder2.getSpanStart(nnVar2);
                                if (spanStart >= i7 && spanStart < indexOf) {
                                    nnVar2.setMinimumLineHeight(i5);
                                }
                                i9++;
                                cls2 = cls3;
                            }
                            cls = cls2;
                            for (kz3 kz3Var2 : (kz3[]) spannableStringBuilder2.getSpans(i7, indexOf, kz3.class)) {
                                int spanStart2 = spannableStringBuilder2.getSpanStart(kz3Var2);
                                if (spanStart2 >= i7 && spanStart2 < indexOf) {
                                    kz3Var2.f = i5;
                                }
                            }
                            es9[] es9VarArr2 = (es9[]) spannableStringBuilder2.getSpans(i7, indexOf, es9.class);
                            int length2 = es9VarArr2.length;
                            int i10 = 0;
                            while (i10 < length2) {
                                es9 es9Var2 = es9VarArr2[i10];
                                int spanStart3 = spannableStringBuilder2.getSpanStart(es9Var2);
                                SpannableStringBuilder spannableStringBuilder3 = spannableStringBuilder2;
                                if (es9Var2.a.a.s > 0 && spanStart3 >= i7 && spanStart3 < indexOf) {
                                    es9Var2.f = i5;
                                }
                                i10++;
                                spannableStringBuilder2 = spannableStringBuilder3;
                            }
                            spannableStringBuilder = spannableStringBuilder2;
                        } else {
                            spannableStringBuilder = spannableStringBuilder2;
                            cls = cls2;
                        }
                        if (!z2) {
                            break;
                        }
                        i7 = indexOf + 1;
                        cls2 = cls;
                        spannableStringBuilder2 = spannableStringBuilder;
                        z3 = true;
                        z4 = false;
                    } else {
                        spannableStringBuilder = spannableStringBuilder2;
                        break;
                    }
                }
                n = spannableStringBuilder;
            }
        }
        int d = ju9.d(n);
        this.s = d;
        if (d == 0 && (n instanceof Spanned)) {
            Spanned spanned2 = (Spanned) n;
            es9[] es9VarArr3 = (es9[]) spanned2.getSpans(0, n.length(), es9.class);
            if (es9VarArr3.length > 0) {
                Arrays.sort(es9VarArr3, new wn(spanned2, (byte) 3));
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(n);
                int length3 = es9VarArr3.length;
                int i11 = 0;
                while (true) {
                    if (i11 < length3) {
                        es9 es9Var3 = es9VarArr3[i11];
                        int spanStart4 = spanned2.getSpanStart(es9Var3);
                        int spanEnd = spanned2.getSpanEnd(es9Var3);
                        if (spanStart4 < 0 || spanEnd <= spanStart4) {
                            break;
                        }
                        et9 et9Var = es9Var3.a.a;
                        if (et9Var.s == 0) {
                            break;
                        }
                        spannableStringBuilder4.replace(spanStart4, spanEnd, et9Var.b.getText());
                        i11++;
                    } else {
                        this.s = ju9.d(spannableStringBuilder4);
                        break;
                    }
                }
            }
        }
        if (this.s > 0 && (n instanceof Spanned)) {
            for (ct9 ct9Var2 : (ct9[]) ((Spanned) n).getSpans(0, n.length(), ct9.class)) {
                if ((ct9Var2.b & 15) == 14) {
                    ct9Var2.d = true;
                }
            }
        }
        if (n instanceof Spanned) {
            ct9[] ct9VarArr4 = (ct9[]) ((Spanned) n).getSpans(0, n.length(), ct9.class);
            int length4 = ct9VarArr4.length;
            for (int i12 = 0; i12 < length4 && (ct9VarArr4[i12].b & 15) == 0; i12++) {
            }
        }
        this.b = xa7.u5(n, ft9Var.w, i, f, 0.0f, false, alignment, false);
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
        ad6 ad6Var = null;
        pxa.c(null, this.b, this.y, this.x);
        if (this.b.getText() instanceof Spanned) {
            Spanned spanned3 = (Spanned) this.b.getText();
            for (ct9 ct9Var3 : (ct9[]) spanned3.getSpans(0, spanned3.length(), ct9.class)) {
                int i14 = ct9Var3.b;
                if (TLObject.hasFlag(i14, 8192)) {
                    int spanStart5 = spanned3.getSpanStart(ct9Var3);
                    int spanEnd2 = spanned3.getSpanEnd(ct9Var3);
                    if (spanStart5 >= 0 && spanEnd2 > spanStart5) {
                        if (ad6Var == null) {
                            ad6Var = new ad6(true);
                            i2 = 0;
                            ad6Var.n = false;
                        } else {
                            i2 = 0;
                        }
                        ad6Var.d(this.b, spanStart5, 0.0f);
                        if (TLObject.hasFlag(i14, 4096)) {
                            i3 = -nm.M(6.0f);
                        } else if (TLObject.hasFlag(i14, 2048)) {
                            i3 = nm.M(2.0f);
                        } else {
                            i3 = i2;
                        }
                        if (i3 != 0) {
                            if (i3 > 0) {
                                f3 = 5.0f;
                            } else {
                                f3 = -2.0f;
                            }
                            i4 = i3 + nm.M(f3);
                        } else {
                            i4 = i2;
                        }
                        ad6Var.o = i4;
                        this.b.getSelectionPath(spanStart5, spanEnd2, ad6Var);
                    }
                }
            }
            if (ad6Var != null) {
                ad6Var.n = true;
                this.J = ad6Var;
            }
        }
    }

    public static qe0 s(Spanned spanned, int i, int i2, TextPaint textPaint) {
        int[] iArr;
        es9[] es9VarArr;
        es9 es9Var;
        int i3;
        int i4;
        ?? obj = new Object();
        int i5 = i2 - i;
        if (i5 > 0) {
            nn[] nnVarArr = (nn[]) spanned.getSpans(i, i2, nn.class);
            kz3[] kz3VarArr = (kz3[]) spanned.getSpans(i, i2, kz3.class);
            if (nnVarArr.length == 0 && kz3VarArr.length == 0) {
                iArr = null;
            } else {
                iArr = new int[i5];
            }
            int length = nnVarArr.length;
            int i6 = 0;
            while (i6 < length) {
                int i7 = i6;
                nn nnVar = nnVarArr[i7];
                int spanStart = spanned.getSpanStart(nnVar);
                int min = Math.min(i2, spanned.getSpanEnd(nnVar));
                if (spanStart >= i && spanStart < i2 && min > spanStart) {
                    int i8 = spanStart - i;
                    iArr[i8] = Math.max(iArr[i8], min);
                    i4 = i7;
                    obj.c = Math.max(obj.c, nnVar.getSize(textPaint, spanned, spanStart, min, null) + 1);
                } else {
                    i4 = i7;
                }
                i6 = i4 + 1;
            }
            for (kz3 kz3Var : kz3VarArr) {
                int spanStart2 = spanned.getSpanStart(kz3Var);
                int min2 = Math.min(i2, spanned.getSpanEnd(kz3Var));
                if (spanStart2 >= i && spanStart2 < i2 && min2 > spanStart2) {
                    int i9 = spanStart2 - i;
                    iArr[i9] = Math.max(iArr[i9], min2);
                    obj.c = Math.max(obj.c, kz3Var.getSize(textPaint, spanned, spanStart2, min2, null));
                }
            }
            es9[] es9VarArr2 = (es9[]) spanned.getSpans(i, i2, es9.class);
            if (es9VarArr2.length > 0) {
                es9VarArr = null;
                for (es9 es9Var2 : es9VarArr2) {
                    int spanStart3 = spanned.getSpanStart(es9Var2);
                    if (es9Var2.a.a.s > 0 && spanStart3 >= i && spanStart3 < i2) {
                        if (es9VarArr == null) {
                            es9VarArr = new es9[i5];
                        }
                        es9VarArr[spanStart3 - i] = es9Var2;
                    }
                }
            } else {
                es9VarArr = null;
            }
            if (iArr != null || es9VarArr != null) {
                int i10 = i;
                while (i10 < i2) {
                    int i11 = i10 - i;
                    if (es9VarArr == null) {
                        es9Var = null;
                    } else {
                        es9Var = es9VarArr[i11];
                    }
                    if (es9Var != null) {
                        cs9 cs9Var = es9Var.a;
                        et9 et9Var = cs9Var.a;
                        et9 et9Var2 = cs9Var.a;
                        if (et9Var.b.getText() instanceof Spanned) {
                            Spanned spanned2 = (Spanned) et9Var2.b.getText();
                            qe0 s = s(spanned2, 0, spanned2.length(), et9Var2.b.getPaint());
                            obj.a += s.a;
                            obj.b = Math.max(1, s.b) + obj.b;
                            obj.c = Math.max(obj.c, s.c);
                            i10 = Math.min(i2, spanned.getSpanEnd(es9Var));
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
        ft9 ft9Var = this.a;
        boolean D = ft9Var.D();
        TextPaint textPaint = ft9Var.w;
        if (D) {
            i = aje.Qc;
        } else {
            i = aje.Pc;
        }
        int u0 = aje.u0(i, ft9Var.D);
        textPaint.setColor(u0);
        if (ft9Var.D()) {
            i2 = aje.Sc;
        } else {
            i2 = aje.Rc;
        }
        textPaint.linkColor = aje.u0(i2, ft9Var.D);
        ad6 ad6Var = this.J;
        if (ad6Var != null) {
            if (X == null) {
                Paint paint = new Paint(1);
                X = paint;
                paint.setPathEffect(ad6.c());
            }
            X.setColor((ft9Var.y.h() & 16777215) | 855638016);
            canvas.drawPath(ad6Var, X);
        }
        if (view != null) {
            view2 = view;
        } else {
            view2 = this.W;
        }
        hd6 hd6Var = this.M;
        if (hd6Var != null && hd6Var.g(canvas) && view2 != null) {
            view2.invalidate();
        }
        StaticLayout staticLayout = this.b;
        AtomicReference atomicReference = this.H;
        ArrayList arrayList = this.x;
        pxa.g(view2, false, u0, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        StaticLayout staticLayout2 = this.b;
        zxa.a(canvas, staticLayout2);
        if (!ft9Var.E()) {
            nn.drawAnimatedEmojis(canvas, this.b, this.I, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
        }
        float f = ft9Var.V;
        if (f > 0.0f) {
            xa7 xa7Var = ft9Var.b;
            if (!ft9Var.O && (xa7Var == null || !gj7.w1(ft9Var.a).o4.B(xa7Var))) {
                z = false;
            } else {
                z = true;
            }
            if (this.L == null) {
                qh6 qh6Var = new qh6();
                this.L = qh6Var;
                qh6Var.D = true;
                ad6 ad6Var2 = new ad6(true);
                this.K = ad6Var2;
                ad6Var2.c = true;
                this.L.m(ad6Var2);
                this.L.k(5.0f);
                this.L.b = -1L;
                this.K.reset();
                this.K.d(staticLayout2, 0, 0.0f);
                this.K.n = false;
                staticLayout2.getSelectionPath(0, staticLayout2.getText().length(), this.K);
                ad6 ad6Var3 = this.K;
                ad6Var3.n = true;
                ad6Var3.a();
                this.L.l();
            }
            qh6 qh6Var2 = this.L;
            if (z) {
                if (qh6Var2.d() || this.L.c()) {
                    qh6 qh6Var3 = this.L;
                    qh6Var3.b = -1L;
                    qh6Var3.c = -1L;
                }
            } else if (!qh6Var2.d() && !this.L.c()) {
                this.L.a();
            }
            if (ft9Var.D()) {
                i3 = aje.Sc;
            } else {
                i3 = aje.Rc;
            }
            int u02 = aje.u0(i3, ft9Var.D);
            this.L.h(aje.q1(0.05f, u02), aje.q1(0.15f, u02), aje.q1(0.1f, u02), aje.q1(0.3f, u02));
            this.L.setAlpha((int) (f * 255.0f));
            this.L.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean e(es9 es9Var, float f, float f2) {
        float M = nm.M(8.0f);
        RectF rectF = es9Var.c;
        if (f < rectF.left - M || f >= rectF.right + M || f2 < rectF.top - M || f2 >= rectF.bottom + M) {
            StaticLayout staticLayout = this.b;
            es9 es9Var2 = null;
            if (staticLayout.getText() instanceof Spanned) {
                Spanned spanned = (Spanned) staticLayout.getText();
                es9[] es9VarArr = (es9[]) spanned.getSpans(0, spanned.length(), es9.class);
                if (es9VarArr.length == 1) {
                    int spanStart = spanned.getSpanStart(es9VarArr[0]);
                    int spanEnd = spanned.getSpanEnd(es9VarArr[0]);
                    int i = 0;
                    while (true) {
                        if (i < spanned.length()) {
                            if ((i < spanStart || i >= spanEnd) && !Character.isWhitespace(spanned.charAt(i))) {
                                break;
                            }
                            i++;
                        } else {
                            es9Var2 = es9VarArr[0];
                            break;
                        }
                    }
                }
            }
            if (es9Var != es9Var2 || !this.V.contains(f, f2)) {
                return false;
            }
        }
        return true;
    }

    public final void f() {
        vm9 vm9Var = this.N;
        if (vm9Var != null) {
            nm.r(vm9Var);
            this.N = null;
        }
    }

    public final void g(android.text.style.CharacterStyle r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.et9.g(android.text.style.CharacterStyle, boolean):void");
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
            nn.release((View) null, this.I);
            this.I = null;
            hd6 hd6Var = this.M;
            if (hd6Var != null) {
                hd6Var.c = null;
            }
            es9[] p = p();
            if (p != null) {
                for (es9 es9Var : p) {
                    View view3 = this.W;
                    es9Var.h = null;
                    es9Var.a.a.h(view3);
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
            this.I = nn.update(0, view, z, this.I, this.b);
            hd6 hd6Var = this.M;
            if (hd6Var != null) {
                hd6Var.c = this.W;
            }
            es9[] p = p();
            if (p != null) {
                for (es9 es9Var : p) {
                    es9Var.a(this.W);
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
        ft9 ft9Var = this.a;
        boolean D = ft9Var.D();
        TextPaint textPaint = ft9Var.w;
        if (D) {
            i2 = aje.Qc;
        } else {
            i2 = aje.Pc;
        }
        int u0 = aje.u0(i2, ft9Var.D);
        textPaint.setColor(u0);
        if (ft9Var.D()) {
            i3 = aje.Sc;
        } else {
            i3 = aje.Rc;
        }
        textPaint.linkColor = aje.u0(i3, ft9Var.D);
        hp7.b(canvas, this.b, i, f, new tg(this, this.W, u0, (byte) 14));
        canvas.restore();
    }

    public final int n() {
        if (this.r) {
            return 0;
        }
        return this.f;
    }

    public final boolean o(CharacterStyle characterStyle, tr9 tr9Var) {
        StaticLayout staticLayout = this.b;
        if (staticLayout.getText() instanceof Spanned) {
            Spanned spanned = (Spanned) staticLayout.getText();
            int spanStart = spanned.getSpanStart(characterStyle);
            int spanEnd = spanned.getSpanEnd(characterStyle);
            if (spanStart >= 0 && spanEnd > spanStart) {
                tr9Var.a = staticLayout;
                tr9Var.b = spanStart;
                tr9Var.c = spanEnd;
                tr9Var.d = staticLayout.getWidth();
                return true;
            }
            return false;
        }
        return false;
    }

    public final es9[] p() {
        StaticLayout staticLayout = this.b;
        if (!(staticLayout.getText() instanceof Spanned)) {
            return null;
        }
        Spanned spanned = (Spanned) staticLayout.getText();
        return (es9[]) spanned.getSpans(0, spanned.length(), es9.class);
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
        ct9 ct9Var;
        ct9 ct9Var2;
        int spanEnd;
        ct9 ct9Var3;
        int spanStart;
        int actionMasked = motionEvent.getActionMasked();
        int n = n() + ((int) motionEvent.getX());
        int y = (int) motionEvent.getY();
        ArrayList arrayList = this.x;
        ft9 ft9Var = this.a;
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
                pxa pxaVar = (pxa) obj;
                if (pxaVar.getBounds().contains(n, y)) {
                    this.P = pxaVar;
                    return true;
                }
            }
            es9[] p = p();
            if (p != null) {
                for (es9 es9Var : p) {
                    if (e(es9Var, n, y)) {
                        cs9 cs9Var = es9Var.a;
                        if (cs9Var.b) {
                            return true;
                        }
                        this.U = es9Var;
                        this.O = false;
                        cs9Var.m(true);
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
                        ld6 ld6Var = new ld6(this.Q, ft9Var.D, f, y, 0);
                        ad6 b = ld6Var.b();
                        b.d(staticLayout, this.R, 0.0f);
                        staticLayout.getSelectionPath(this.R, this.S, b);
                        hd6 hd6Var = this.M;
                        if (hd6Var == null) {
                            hd6Var = new hd6(this.W);
                            this.M = hd6Var;
                        }
                        hd6Var.a(ld6Var, null);
                        View view2 = this.W;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        u();
                        return true;
                    }
                    ct9[] ct9VarArr = (ct9[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ct9.class);
                    if (ct9VarArr != null) {
                        int length = ct9VarArr.length;
                        int i3 = 0;
                        while (i3 < length) {
                            z2 = z3;
                            ct9Var = ct9VarArr[i3];
                            if (TLObject.hasFlag(ct9Var.b, 256)) {
                                break;
                            }
                            i3++;
                            z3 = z2;
                        }
                    }
                    z2 = z3;
                    ct9Var = null;
                    if (ct9Var != null) {
                        int spanStart2 = spannable.getSpanStart(ct9Var);
                        int spanEnd2 = spannable.getSpanEnd(ct9Var);
                        while (spanStart2 > 0) {
                            int i4 = spanStart2 - 1;
                            ct9[] ct9VarArr2 = (ct9[]) spannable.getSpans(i4, i4, ct9.class);
                            int length2 = ct9VarArr2.length;
                            int i5 = i;
                            while (true) {
                                if (i5 < length2) {
                                    ct9Var3 = ct9VarArr2[i5];
                                    if (TLObject.hasFlag(ct9Var3.b, 256)) {
                                        break;
                                    }
                                    i5++;
                                } else {
                                    ct9Var3 = null;
                                    break;
                                }
                            }
                            if (ct9Var3 == null || (spanStart = spannable.getSpanStart(ct9Var3)) >= spanStart2) {
                                break;
                            }
                            spanStart2 = spanStart;
                            i = 0;
                        }
                        while (spanEnd2 < spannable.length()) {
                            ct9[] ct9VarArr3 = (ct9[]) spannable.getSpans(spanEnd2, spanEnd2, ct9.class);
                            int length3 = ct9VarArr3.length;
                            int i6 = 0;
                            while (true) {
                                if (i6 < length3) {
                                    ct9Var2 = ct9VarArr3[i6];
                                    if (TLObject.hasFlag(ct9Var2.b, 256)) {
                                        break;
                                    }
                                    i6++;
                                } else {
                                    ct9Var2 = null;
                                    break;
                                }
                            }
                            if (ct9Var2 == null || (spanEnd = spannable.getSpanEnd(ct9Var2)) <= spanEnd2) {
                                break;
                            }
                            spanEnd2 = spanEnd;
                        }
                        this.Q = ct9Var;
                        this.R = spanStart2;
                        this.S = spanEnd2;
                        this.O = false;
                        ld6 ld6Var2 = new ld6(ct9Var, ft9Var.D, f, y, 0);
                        ad6 b2 = ld6Var2.b();
                        b2.d(staticLayout, spanStart2, 0.0f);
                        staticLayout.getSelectionPath(spanStart2, spanEnd2, b2);
                        hd6 hd6Var2 = this.M;
                        if (hd6Var2 == null) {
                            hd6Var2 = new hd6(this.W);
                            this.M = hd6Var2;
                        }
                        hd6Var2.a(ld6Var2, null);
                        View view3 = this.W;
                        if (view3 != null) {
                            view3.invalidate();
                        }
                        u();
                        return z2;
                    }
                    nn[] nnVarArr = (nn[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, nn.class);
                    if (nnVarArr != null && nnVarArr.length > 0) {
                        this.T = nnVarArr[0];
                        return z2;
                    }
                }
            }
            return false;
        } else if (actionMasked == 2) {
            es9 es9Var2 = this.U;
            if (es9Var2 != null) {
                if (e(es9Var2, n, y)) {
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
                es9 es9Var3 = this.U;
                this.U = null;
                es9Var3.a.m(false);
                if (!this.O) {
                    View view4 = this.W;
                    if (view4 != null) {
                        view4.playSoundEffect(0);
                    }
                    od2 od2Var = ft9Var.E;
                    hd2 hd2Var = ft9Var.F;
                    if (od2Var != null && hd2Var != null) {
                        hd2Var.P0(od2Var, es9Var3.b);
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
                this.P.q = new dt9(this, view5, ft9Var);
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj2 = arrayList.get(i7);
                    i7++;
                    ((pxa) obj2).j(n, y, sqrt, false);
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
                hd6 hd6Var3 = this.M;
                if (hd6Var3 != null) {
                    hd6Var3.e(true);
                }
                this.Q = null;
                this.O = false;
                return true;
            } else {
                nn nnVar = this.T;
                if (nnVar == null) {
                    return false;
                }
                this.T = null;
                od2 od2Var2 = ft9Var.E;
                hd2 hd2Var2 = ft9Var.F;
                if (od2Var2 != null && hd2Var2 != null) {
                    View view6 = this.W;
                    if (view6 != null) {
                        view6.playSoundEffect(0);
                    }
                    hd2Var2.J1(nnVar);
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
                hd6 hd6Var4 = this.M;
                if (hd6Var4 != null) {
                    hd6Var4.e(true);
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
        vm9 vm9Var = new vm9(this, (byte) 9);
        this.N = vm9Var;
        nm.i3(vm9Var, ViewConfiguration.getLongPressTimeout());
    }

    public et9(ft9 ft9Var, CharSequence charSequence, int i, Layout.Alignment alignment) {
        this(ft9Var, charSequence, i, alignment, 1.0f);
    }

    public et9(ft9 ft9Var, CharSequence charSequence, int i) {
        this(ft9Var, charSequence, i, Layout.Alignment.ALIGN_NORMAL);
    }
}
