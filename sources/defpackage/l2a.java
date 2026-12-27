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
public final class l2a implements aqd, hmd {
    public static Paint X;
    public final AtomicReference H;
    public wn I;
    public final fj6 J;
    public fj6 K;
    public wn6 L;
    public mj6 M;
    public ay9 N;
    public boolean O;
    public r8b P;
    public CharacterStyle Q;
    public int R;
    public int S;
    public ao T;
    public l1a U;
    public final RectF V;
    public View W;
    public final m2a a;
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

    public l2a(m2a m2aVar, CharSequence charSequence, int i, Layout.Alignment alignment, float f) {
        Paint.FontMetricsInt fontMetricsInt;
        boolean z;
        float f2;
        j2a[] j2aVarArr;
        int i2;
        int i3;
        int i4;
        float f3;
        j2a[] j2aVarArr2;
        l1a[] l1aVarArr;
        boolean z2;
        TextPaint textPaint;
        int i5;
        m24[] m24VarArr;
        j2a[] j2aVarArr3;
        this.x = new ArrayList();
        this.y = new Stack();
        this.H = new AtomicReference();
        this.V = new RectF();
        this.a = m2aVar;
        TextPaint textPaint2 = m2aVar.w;
        Paint.FontMetricsInt fontMetricsInt2 = textPaint2.getFontMetricsInt();
        boolean z3 = true;
        boolean z4 = false;
        if (g19.B(charSequence)) {
            for (j2a j2aVar : (j2a[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), j2a.class)) {
                int i6 = j2aVar.b & 15;
                if (i6 >= 1 && i6 <= 6) {
                    TextPaint textPaint3 = new TextPaint(textPaint2);
                    j2aVar.a(textPaint3);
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
        CharSequence n = p24.n(charSequence, fontMetricsInt, false, null, 0, f2, 0);
        if (n instanceof Spanned) {
            Spanned spanned = (Spanned) n;
            if (((ao[]) spanned.getSpans(0, spanned.length(), ao.class)).length != 0 || ((m24[]) spanned.getSpans(0, spanned.length(), m24.class)).length != 0 || ((l1a[]) spanned.getSpans(0, spanned.length(), l1a.class)).length != 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(n);
                for (ao aoVar : (ao[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ao.class)) {
                    aoVar.setPreserveFontMetrics(true);
                }
                for (m24 m24Var : (m24[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), m24.class)) {
                    m24Var.e = true;
                }
                for (l1a l1aVar : (l1a[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), l1a.class)) {
                    if (l1aVar.a.a.s > 0) {
                        l1aVar.e = true;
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
                    jf0 s = s(spannableStringBuilder, i7, indexOf, textPaint2);
                    int i8 = s.b;
                    if (i8 > 0 && s.a * 100 >= i8 * 70 && (i5 = s.c) > 0) {
                        ao[] aoVarArr = (ao[]) spannableStringBuilder.getSpans(i7, indexOf, ao.class);
                        int length = aoVarArr.length;
                        int i9 = 0;
                        while (i9 < length) {
                            ao aoVar2 = aoVarArr[i9];
                            TextPaint textPaint4 = textPaint2;
                            int spanStart = spannableStringBuilder.getSpanStart(aoVar2);
                            if (spanStart >= i7 && spanStart < indexOf) {
                                aoVar2.setMinimumLineHeight(i5);
                            }
                            i9++;
                            textPaint2 = textPaint4;
                        }
                        textPaint = textPaint2;
                        for (m24 m24Var2 : (m24[]) spannableStringBuilder.getSpans(i7, indexOf, m24.class)) {
                            int spanStart2 = spannableStringBuilder.getSpanStart(m24Var2);
                            if (spanStart2 >= i7 && spanStart2 < indexOf) {
                                m24Var2.f = i5;
                            }
                        }
                        l1a[] l1aVarArr2 = (l1a[]) spannableStringBuilder.getSpans(i7, indexOf, l1a.class);
                        int length2 = l1aVarArr2.length;
                        int i10 = 0;
                        while (i10 < length2) {
                            l1a l1aVar2 = l1aVarArr2[i10];
                            int spanStart3 = spannableStringBuilder.getSpanStart(l1aVar2);
                            l1a[] l1aVarArr3 = l1aVarArr2;
                            if (l1aVar2.a.a.s > 0 && spanStart3 >= i7 && spanStart3 < indexOf) {
                                l1aVar2.f = i5;
                            }
                            i10++;
                            l1aVarArr2 = l1aVarArr3;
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
        int d = r3a.d(n);
        this.s = d;
        if (d == 0 && (n instanceof Spanned)) {
            Spanned spanned2 = (Spanned) n;
            l1a[] l1aVarArr4 = (l1a[]) spanned2.getSpans(0, n.length(), l1a.class);
            if (l1aVarArr4.length > 0) {
                Arrays.sort(l1aVarArr4, new ko(spanned2, (byte) 3));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(n);
                int length3 = l1aVarArr4.length;
                int i11 = 0;
                while (true) {
                    if (i11 < length3) {
                        l1a l1aVar3 = l1aVarArr4[i11];
                        int spanStart4 = spanned2.getSpanStart(l1aVar3);
                        int spanEnd = spanned2.getSpanEnd(l1aVar3);
                        if (spanStart4 < 0 || spanEnd <= spanStart4) {
                            break;
                        }
                        l2a l2aVar = l1aVar3.a.a;
                        if (l2aVar.s == 0) {
                            break;
                        }
                        spannableStringBuilder2.replace(spanStart4, spanEnd, l2aVar.b.getText());
                        i11++;
                    } else {
                        this.s = r3a.d(spannableStringBuilder2);
                        break;
                    }
                }
            }
        }
        if (this.s > 0 && (n instanceof Spanned)) {
            for (j2a j2aVar2 : (j2a[]) ((Spanned) n).getSpans(0, n.length(), j2a.class)) {
                if ((j2aVar2.b & 15) == 14) {
                    j2aVar2.d = true;
                }
            }
        }
        if (n instanceof Spanned) {
            j2a[] j2aVarArr4 = (j2a[]) ((Spanned) n).getSpans(0, n.length(), j2a.class);
            int length4 = j2aVarArr4.length;
            for (int i12 = 0; i12 < length4 && (j2aVarArr4[i12].b & 15) == 0; i12++) {
            }
        }
        this.b = vh7.t5(n, m2aVar.w, i, f, 0.0f, false, alignment, false);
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
        fj6 fj6Var = null;
        r8b.c(null, this.b, this.y, this.x);
        if (this.b.getText() instanceof Spanned) {
            Spanned spanned3 = (Spanned) this.b.getText();
            for (j2a j2aVar3 : (j2a[]) spanned3.getSpans(0, spanned3.length(), j2a.class)) {
                int i14 = j2aVar3.b;
                if (TLObject.hasFlag(i14, 8192)) {
                    int spanStart5 = spanned3.getSpanStart(j2aVar3);
                    int spanEnd2 = spanned3.getSpanEnd(j2aVar3);
                    if (spanStart5 >= 0 && spanEnd2 > spanStart5) {
                        if (fj6Var == null) {
                            fj6Var = new fj6(true);
                            i2 = 0;
                            fj6Var.n = false;
                        } else {
                            i2 = 0;
                        }
                        fj6Var.d(this.b, spanStart5, 0.0f);
                        if (TLObject.hasFlag(i14, 4096)) {
                            i3 = -an.M(6.0f);
                        } else if (TLObject.hasFlag(i14, 2048)) {
                            i3 = an.M(2.0f);
                        } else {
                            i3 = i2;
                        }
                        if (i3 != 0) {
                            if (i3 > 0) {
                                f3 = 5.0f;
                            } else {
                                f3 = -2.0f;
                            }
                            i4 = i3 + an.M(f3);
                        } else {
                            i4 = i2;
                        }
                        fj6Var.o = i4;
                        this.b.getSelectionPath(spanStart5, spanEnd2, fj6Var);
                    }
                }
            }
            if (fj6Var != null) {
                fj6Var.n = true;
                this.J = fj6Var;
            }
        }
    }

    public static jf0 s(Spanned spanned, int i, int i2, TextPaint textPaint) {
        int[] iArr;
        l1a[] l1aVarArr;
        l1a l1aVar;
        int i3;
        int i4;
        ?? obj = new Object();
        int i5 = i2 - i;
        if (i5 > 0) {
            ao[] aoVarArr = (ao[]) spanned.getSpans(i, i2, ao.class);
            m24[] m24VarArr = (m24[]) spanned.getSpans(i, i2, m24.class);
            if (aoVarArr.length == 0 && m24VarArr.length == 0) {
                iArr = null;
            } else {
                iArr = new int[i5];
            }
            int length = aoVarArr.length;
            int i6 = 0;
            while (i6 < length) {
                int i7 = i6;
                ao aoVar = aoVarArr[i7];
                int spanStart = spanned.getSpanStart(aoVar);
                int min = Math.min(i2, spanned.getSpanEnd(aoVar));
                if (spanStart >= i && spanStart < i2 && min > spanStart) {
                    int i8 = spanStart - i;
                    iArr[i8] = Math.max(iArr[i8], min);
                    i4 = i7;
                    obj.c = Math.max(obj.c, aoVar.getSize(textPaint, spanned, spanStart, min, null) + 1);
                } else {
                    i4 = i7;
                }
                i6 = i4 + 1;
            }
            for (m24 m24Var : m24VarArr) {
                int spanStart2 = spanned.getSpanStart(m24Var);
                int min2 = Math.min(i2, spanned.getSpanEnd(m24Var));
                if (spanStart2 >= i && spanStart2 < i2 && min2 > spanStart2) {
                    int i9 = spanStart2 - i;
                    iArr[i9] = Math.max(iArr[i9], min2);
                    obj.c = Math.max(obj.c, m24Var.getSize(textPaint, spanned, spanStart2, min2, null));
                }
            }
            l1a[] l1aVarArr2 = (l1a[]) spanned.getSpans(i, i2, l1a.class);
            if (l1aVarArr2.length > 0) {
                l1aVarArr = null;
                for (l1a l1aVar2 : l1aVarArr2) {
                    int spanStart3 = spanned.getSpanStart(l1aVar2);
                    if (l1aVar2.a.a.s > 0 && spanStart3 >= i && spanStart3 < i2) {
                        if (l1aVarArr == null) {
                            l1aVarArr = new l1a[i5];
                        }
                        l1aVarArr[spanStart3 - i] = l1aVar2;
                    }
                }
            } else {
                l1aVarArr = null;
            }
            if (iArr != null || l1aVarArr != null) {
                int i10 = i;
                while (i10 < i2) {
                    int i11 = i10 - i;
                    if (l1aVarArr == null) {
                        l1aVar = null;
                    } else {
                        l1aVar = l1aVarArr[i11];
                    }
                    if (l1aVar != null) {
                        j1a j1aVar = l1aVar.a;
                        l2a l2aVar = j1aVar.a;
                        l2a l2aVar2 = j1aVar.a;
                        if (l2aVar.b.getText() instanceof Spanned) {
                            Spanned spanned2 = (Spanned) l2aVar2.b.getText();
                            jf0 s = s(spanned2, 0, spanned2.length(), l2aVar2.b.getPaint());
                            obj.a += s.a;
                            obj.b = Math.max(1, s.b) + obj.b;
                            obj.c = Math.max(obj.c, s.c);
                            i10 = Math.min(i2, spanned.getSpanEnd(l1aVar));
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
        m2a m2aVar = this.a;
        boolean D = m2aVar.D();
        TextPaint textPaint = m2aVar.w;
        if (D) {
            i = ord.Qc;
        } else {
            i = ord.Pc;
        }
        int u0 = ord.u0(i, m2aVar.D);
        textPaint.setColor(u0);
        if (m2aVar.D()) {
            i2 = ord.Sc;
        } else {
            i2 = ord.Rc;
        }
        textPaint.linkColor = ord.u0(i2, m2aVar.D);
        fj6 fj6Var = this.J;
        if (fj6Var != null) {
            if (X == null) {
                Paint paint = new Paint(1);
                X = paint;
                paint.setPathEffect(fj6.c());
            }
            X.setColor((m2aVar.y.h() & 16777215) | 855638016);
            canvas.drawPath(fj6Var, X);
        }
        if (view != null) {
            view2 = view;
        } else {
            view2 = this.W;
        }
        mj6 mj6Var = this.M;
        if (mj6Var != null && mj6Var.g(canvas) && view2 != null) {
            view2.invalidate();
        }
        StaticLayout staticLayout = this.b;
        AtomicReference atomicReference = this.H;
        ArrayList arrayList = this.x;
        r8b.g(view2, false, u0, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        StaticLayout staticLayout2 = this.b;
        b9b.a(canvas, staticLayout2);
        if (!m2aVar.E()) {
            ao.drawAnimatedEmojis(canvas, this.b, this.I, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
        }
        float f = m2aVar.V;
        if (f > 0.0f) {
            vh7 vh7Var = m2aVar.b;
            if (!m2aVar.O && (vh7Var == null || !kq7.w1(m2aVar.a).o4.B(vh7Var))) {
                z = false;
            } else {
                z = true;
            }
            if (this.L == null) {
                wn6 wn6Var = new wn6();
                this.L = wn6Var;
                wn6Var.D = true;
                fj6 fj6Var2 = new fj6(true);
                this.K = fj6Var2;
                fj6Var2.c = true;
                this.L.m(fj6Var2);
                this.L.k(5.0f);
                this.L.b = -1L;
                this.K.reset();
                this.K.d(staticLayout2, 0, 0.0f);
                this.K.n = false;
                staticLayout2.getSelectionPath(0, staticLayout2.getText().length(), this.K);
                fj6 fj6Var3 = this.K;
                fj6Var3.n = true;
                fj6Var3.a();
                this.L.l();
            }
            wn6 wn6Var2 = this.L;
            if (z) {
                if (wn6Var2.d() || this.L.c()) {
                    wn6 wn6Var3 = this.L;
                    wn6Var3.b = -1L;
                    wn6Var3.c = -1L;
                }
            } else if (!wn6Var2.d() && !this.L.c()) {
                this.L.a();
            }
            if (m2aVar.D()) {
                i3 = ord.Sc;
            } else {
                i3 = ord.Rc;
            }
            int u02 = ord.u0(i3, m2aVar.D);
            this.L.h(ord.q1(0.05f, u02), ord.q1(0.15f, u02), ord.q1(0.1f, u02), ord.q1(0.3f, u02));
            this.L.setAlpha((int) (f * 255.0f));
            this.L.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean e(l1a l1aVar, float f, float f2) {
        float M = an.M(8.0f);
        RectF rectF = l1aVar.c;
        if (f < rectF.left - M || f >= rectF.right + M || f2 < rectF.top - M || f2 >= rectF.bottom + M) {
            StaticLayout staticLayout = this.b;
            l1a l1aVar2 = null;
            if (staticLayout.getText() instanceof Spanned) {
                Spanned spanned = (Spanned) staticLayout.getText();
                l1a[] l1aVarArr = (l1a[]) spanned.getSpans(0, spanned.length(), l1a.class);
                if (l1aVarArr.length == 1) {
                    int spanStart = spanned.getSpanStart(l1aVarArr[0]);
                    int spanEnd = spanned.getSpanEnd(l1aVarArr[0]);
                    int i = 0;
                    while (true) {
                        if (i < spanned.length()) {
                            if ((i < spanStart || i >= spanEnd) && !Character.isWhitespace(spanned.charAt(i))) {
                                break;
                            }
                            i++;
                        } else {
                            l1aVar2 = l1aVarArr[0];
                            break;
                        }
                    }
                }
            }
            if (l1aVar != l1aVar2 || !this.V.contains(f, f2)) {
                return false;
            }
        }
        return true;
    }

    public final void f() {
        ay9 ay9Var = this.N;
        if (ay9Var != null) {
            an.r(ay9Var);
            this.N = null;
        }
    }

    public final void g(android.text.style.CharacterStyle r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l2a.g(android.text.style.CharacterStyle, boolean):void");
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
            ao.release((View) null, this.I);
            this.I = null;
            mj6 mj6Var = this.M;
            if (mj6Var != null) {
                mj6Var.c = null;
            }
            l1a[] p = p();
            if (p != null) {
                for (l1a l1aVar : p) {
                    View view3 = this.W;
                    l1aVar.h = null;
                    l1aVar.a.a.h(view3);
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
            this.I = ao.update(0, view, z, this.I, this.b);
            mj6 mj6Var = this.M;
            if (mj6Var != null) {
                mj6Var.c = this.W;
            }
            l1a[] p = p();
            if (p != null) {
                for (l1a l1aVar : p) {
                    l1aVar.a(this.W);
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
        m2a m2aVar = this.a;
        boolean D = m2aVar.D();
        TextPaint textPaint = m2aVar.w;
        if (D) {
            i2 = ord.Qc;
        } else {
            i2 = ord.Pc;
        }
        int u0 = ord.u0(i2, m2aVar.D);
        textPaint.setColor(u0);
        if (m2aVar.D()) {
            i3 = ord.Sc;
        } else {
            i3 = ord.Rc;
        }
        textPaint.linkColor = ord.u0(i3, m2aVar.D);
        lw7.b(canvas, this.b, i, f, new wg(this, this.W, u0, (byte) 14));
        canvas.restore();
    }

    public final int n() {
        if (this.r) {
            return 0;
        }
        return this.f;
    }

    public final boolean o(CharacterStyle characterStyle, a1a a1aVar) {
        StaticLayout staticLayout = this.b;
        if (staticLayout.getText() instanceof Spanned) {
            Spanned spanned = (Spanned) staticLayout.getText();
            int spanStart = spanned.getSpanStart(characterStyle);
            int spanEnd = spanned.getSpanEnd(characterStyle);
            if (spanStart >= 0 && spanEnd > spanStart) {
                a1aVar.a = staticLayout;
                a1aVar.b = spanStart;
                a1aVar.c = spanEnd;
                a1aVar.d = staticLayout.getWidth();
                return true;
            }
            return false;
        }
        return false;
    }

    public final l1a[] p() {
        StaticLayout staticLayout = this.b;
        if (!(staticLayout.getText() instanceof Spanned)) {
            return null;
        }
        Spanned spanned = (Spanned) staticLayout.getText();
        return (l1a[]) spanned.getSpans(0, spanned.length(), l1a.class);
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
        j2a j2aVar;
        j2a j2aVar2;
        int spanEnd;
        j2a j2aVar3;
        int spanStart;
        int actionMasked = motionEvent.getActionMasked();
        int n = n() + ((int) motionEvent.getX());
        int y = (int) motionEvent.getY();
        ArrayList arrayList = this.x;
        m2a m2aVar = this.a;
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
                r8b r8bVar = (r8b) obj;
                if (r8bVar.getBounds().contains(n, y)) {
                    this.P = r8bVar;
                    return true;
                }
            }
            l1a[] p = p();
            if (p != null) {
                for (l1a l1aVar : p) {
                    if (e(l1aVar, n, y)) {
                        j1a j1aVar = l1aVar.a;
                        if (j1aVar.b) {
                            return true;
                        }
                        this.U = l1aVar;
                        this.O = false;
                        j1aVar.m(true);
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
                        qj6 qj6Var = new qj6(this.Q, m2aVar.D, f, y, 0);
                        fj6 b = qj6Var.b();
                        b.d(staticLayout, this.R, 0.0f);
                        staticLayout.getSelectionPath(this.R, this.S, b);
                        mj6 mj6Var = this.M;
                        if (mj6Var == null) {
                            mj6Var = new mj6(this.W);
                            this.M = mj6Var;
                        }
                        mj6Var.a(qj6Var, null);
                        View view2 = this.W;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        u();
                        return true;
                    }
                    j2a[] j2aVarArr = (j2a[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, j2a.class);
                    if (j2aVarArr != null) {
                        int length = j2aVarArr.length;
                        int i3 = 0;
                        while (i3 < length) {
                            z2 = z3;
                            j2aVar = j2aVarArr[i3];
                            if (TLObject.hasFlag(j2aVar.b, 256)) {
                                break;
                            }
                            i3++;
                            z3 = z2;
                        }
                    }
                    z2 = z3;
                    j2aVar = null;
                    if (j2aVar != null) {
                        int spanStart2 = spannable.getSpanStart(j2aVar);
                        int spanEnd2 = spannable.getSpanEnd(j2aVar);
                        while (spanStart2 > 0) {
                            int i4 = spanStart2 - 1;
                            j2a[] j2aVarArr2 = (j2a[]) spannable.getSpans(i4, i4, j2a.class);
                            int length2 = j2aVarArr2.length;
                            int i5 = i;
                            while (true) {
                                if (i5 < length2) {
                                    j2aVar3 = j2aVarArr2[i5];
                                    if (TLObject.hasFlag(j2aVar3.b, 256)) {
                                        break;
                                    }
                                    i5++;
                                } else {
                                    j2aVar3 = null;
                                    break;
                                }
                            }
                            if (j2aVar3 == null || (spanStart = spannable.getSpanStart(j2aVar3)) >= spanStart2) {
                                break;
                            }
                            spanStart2 = spanStart;
                            i = 0;
                        }
                        while (spanEnd2 < spannable.length()) {
                            j2a[] j2aVarArr3 = (j2a[]) spannable.getSpans(spanEnd2, spanEnd2, j2a.class);
                            int length3 = j2aVarArr3.length;
                            int i6 = 0;
                            while (true) {
                                if (i6 < length3) {
                                    j2aVar2 = j2aVarArr3[i6];
                                    if (TLObject.hasFlag(j2aVar2.b, 256)) {
                                        break;
                                    }
                                    i6++;
                                } else {
                                    j2aVar2 = null;
                                    break;
                                }
                            }
                            if (j2aVar2 == null || (spanEnd = spannable.getSpanEnd(j2aVar2)) <= spanEnd2) {
                                break;
                            }
                            spanEnd2 = spanEnd;
                        }
                        this.Q = j2aVar;
                        this.R = spanStart2;
                        this.S = spanEnd2;
                        this.O = false;
                        qj6 qj6Var2 = new qj6(j2aVar, m2aVar.D, f, y, 0);
                        fj6 b2 = qj6Var2.b();
                        b2.d(staticLayout, spanStart2, 0.0f);
                        staticLayout.getSelectionPath(spanStart2, spanEnd2, b2);
                        mj6 mj6Var2 = this.M;
                        if (mj6Var2 == null) {
                            mj6Var2 = new mj6(this.W);
                            this.M = mj6Var2;
                        }
                        mj6Var2.a(qj6Var2, null);
                        View view3 = this.W;
                        if (view3 != null) {
                            view3.invalidate();
                        }
                        u();
                        return z2;
                    }
                    ao[] aoVarArr = (ao[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ao.class);
                    if (aoVarArr != null && aoVarArr.length > 0) {
                        this.T = aoVarArr[0];
                        return z2;
                    }
                }
            }
            return false;
        } else if (actionMasked == 2) {
            l1a l1aVar2 = this.U;
            if (l1aVar2 != null) {
                if (e(l1aVar2, n, y)) {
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
                l1a l1aVar3 = this.U;
                this.U = null;
                l1aVar3.a.m(false);
                if (!this.O) {
                    View view4 = this.W;
                    if (view4 != null) {
                        view4.playSoundEffect(0);
                    }
                    wf2 wf2Var = m2aVar.E;
                    pf2 pf2Var = m2aVar.F;
                    if (wf2Var != null && pf2Var != null) {
                        pf2Var.I0(wf2Var, l1aVar3.b);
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
                this.P.q = new k2a(this, view5, m2aVar);
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj2 = arrayList.get(i7);
                    i7++;
                    ((r8b) obj2).j(n, y, sqrt, false);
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
                mj6 mj6Var3 = this.M;
                if (mj6Var3 != null) {
                    mj6Var3.e(true);
                }
                this.Q = null;
                this.O = false;
                return true;
            } else {
                ao aoVar = this.T;
                if (aoVar == null) {
                    return false;
                }
                this.T = null;
                wf2 wf2Var2 = m2aVar.E;
                pf2 pf2Var2 = m2aVar.F;
                if (wf2Var2 != null && pf2Var2 != null) {
                    View view6 = this.W;
                    if (view6 != null) {
                        view6.playSoundEffect(0);
                    }
                    pf2Var2.B1(aoVar);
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
                mj6 mj6Var4 = this.M;
                if (mj6Var4 != null) {
                    mj6Var4.e(true);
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
        ay9 ay9Var = new ay9(this, (byte) 6);
        this.N = ay9Var;
        an.i3(ay9Var, ViewConfiguration.getLongPressTimeout());
    }

    public l2a(m2a m2aVar, SpannableStringBuilder spannableStringBuilder, int i, Layout.Alignment alignment) {
        this(m2aVar, spannableStringBuilder, i, alignment, 1.0f);
    }

    public l2a(m2a m2aVar, SpannableStringBuilder spannableStringBuilder, int i) {
        this(m2aVar, spannableStringBuilder, i, Layout.Alignment.ALIGN_NORMAL);
    }
}
