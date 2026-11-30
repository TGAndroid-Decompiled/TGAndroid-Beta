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
public final class vo9 implements iqb, omb {
    public static Paint U;
    public final AtomicReference E;
    public dm F;
    public final l86 G;
    public l86 H;
    public dd6 I;
    public s86 J;
    public j99 K;
    public boolean L;
    public hta M;
    public CharacterStyle N;
    public int O;
    public int P;
    public hm Q;
    public vn9 R;
    public final RectF S;
    public View T;
    public final wo9 a;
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

    public vo9(wo9 wo9Var, CharSequence charSequence, int i, Layout.Alignment alignment, float f) {
        Paint.FontMetricsInt fontMetricsInt;
        boolean z;
        float f2;
        to9[] to9VarArr;
        int i2;
        int i3;
        int i4;
        float f3;
        to9[] to9VarArr2;
        vn9[] vn9VarArr;
        boolean z2;
        TextPaint textPaint;
        int i5;
        yv3[] yv3VarArr;
        to9[] to9VarArr3;
        this.x = new ArrayList();
        this.y = new Stack();
        this.E = new AtomicReference();
        this.S = new RectF();
        this.a = wo9Var;
        TextPaint textPaint2 = wo9Var.w;
        Paint.FontMetricsInt fontMetricsInt2 = textPaint2.getFontMetricsInt();
        boolean z3 = true;
        boolean z4 = false;
        if (tn8.A(charSequence)) {
            for (to9 to9Var : (to9[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), to9.class)) {
                int i6 = to9Var.b & 15;
                if (i6 >= 1 && i6 <= 6) {
                    TextPaint textPaint3 = new TextPaint(textPaint2);
                    to9Var.a(textPaint3);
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
        CharSequence n = bw3.n(charSequence, fontMetricsInt, false, null, 0, f2, 0);
        if (n instanceof Spanned) {
            Spanned spanned = (Spanned) n;
            if (((hm[]) spanned.getSpans(0, spanned.length(), hm.class)).length != 0 || ((yv3[]) spanned.getSpans(0, spanned.length(), yv3.class)).length != 0 || ((vn9[]) spanned.getSpans(0, spanned.length(), vn9.class)).length != 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(n);
                for (hm hmVar : (hm[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), hm.class)) {
                    hmVar.setPreserveFontMetrics(true);
                }
                for (yv3 yv3Var : (yv3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), yv3.class)) {
                    yv3Var.e = true;
                }
                for (vn9 vn9Var : (vn9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), vn9.class)) {
                    if (vn9Var.a.a.s > 0) {
                        vn9Var.e = true;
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
                    rc0 s = s(spannableStringBuilder, i7, indexOf, textPaint2);
                    int i8 = s.b;
                    if (i8 > 0 && s.a * 100 >= i8 * 70 && (i5 = s.c) > 0) {
                        hm[] hmVarArr = (hm[]) spannableStringBuilder.getSpans(i7, indexOf, hm.class);
                        int length = hmVarArr.length;
                        int i9 = 0;
                        while (i9 < length) {
                            hm hmVar2 = hmVarArr[i9];
                            TextPaint textPaint4 = textPaint2;
                            int spanStart = spannableStringBuilder.getSpanStart(hmVar2);
                            if (spanStart >= i7 && spanStart < indexOf) {
                                hmVar2.setMinimumLineHeight(i5);
                            }
                            i9++;
                            textPaint2 = textPaint4;
                        }
                        textPaint = textPaint2;
                        for (yv3 yv3Var2 : (yv3[]) spannableStringBuilder.getSpans(i7, indexOf, yv3.class)) {
                            int spanStart2 = spannableStringBuilder.getSpanStart(yv3Var2);
                            if (spanStart2 >= i7 && spanStart2 < indexOf) {
                                yv3Var2.f = i5;
                            }
                        }
                        vn9[] vn9VarArr2 = (vn9[]) spannableStringBuilder.getSpans(i7, indexOf, vn9.class);
                        int length2 = vn9VarArr2.length;
                        int i10 = 0;
                        while (i10 < length2) {
                            vn9 vn9Var2 = vn9VarArr2[i10];
                            int spanStart3 = spannableStringBuilder.getSpanStart(vn9Var2);
                            vn9[] vn9VarArr3 = vn9VarArr2;
                            if (vn9Var2.a.a.s > 0 && spanStart3 >= i7 && spanStart3 < indexOf) {
                                vn9Var2.f = i5;
                            }
                            i10++;
                            vn9VarArr2 = vn9VarArr3;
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
        int d = cq9.d(n);
        this.s = d;
        if (d == 0 && (n instanceof Spanned)) {
            Spanned spanned2 = (Spanned) n;
            vn9[] vn9VarArr4 = (vn9[]) spanned2.getSpans(0, n.length(), vn9.class);
            if (vn9VarArr4.length > 0) {
                Arrays.sort(vn9VarArr4, new lb2(spanned2, (byte) 2));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(n);
                int length3 = vn9VarArr4.length;
                int i11 = 0;
                while (true) {
                    if (i11 < length3) {
                        vn9 vn9Var3 = vn9VarArr4[i11];
                        int spanStart4 = spanned2.getSpanStart(vn9Var3);
                        int spanEnd = spanned2.getSpanEnd(vn9Var3);
                        if (spanStart4 < 0 || spanEnd <= spanStart4) {
                            break;
                        }
                        vo9 vo9Var = vn9Var3.a.a;
                        if (vo9Var.s == 0) {
                            break;
                        }
                        spannableStringBuilder2.replace(spanStart4, spanEnd, vo9Var.b.getText());
                        i11++;
                    } else {
                        this.s = cq9.d(spannableStringBuilder2);
                        break;
                    }
                }
            }
        }
        if (this.s > 0 && (n instanceof Spanned)) {
            for (to9 to9Var2 : (to9[]) ((Spanned) n).getSpans(0, n.length(), to9.class)) {
                if ((to9Var2.b & 15) == 14) {
                    to9Var2.d = true;
                }
            }
        }
        if (n instanceof Spanned) {
            to9[] to9VarArr4 = (to9[]) ((Spanned) n).getSpans(0, n.length(), to9.class);
            int length4 = to9VarArr4.length;
            for (int i12 = 0; i12 < length4 && (to9VarArr4[i12].b & 15) == 0; i12++) {
            }
        }
        this.b = a77.f5(f, 0.0f, i, alignment, wo9Var.w, n, false);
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
        l86 l86Var = null;
        hta.c(null, this.b, this.y, this.x);
        if (this.b.getText() instanceof Spanned) {
            Spanned spanned3 = (Spanned) this.b.getText();
            for (to9 to9Var3 : (to9[]) spanned3.getSpans(0, spanned3.length(), to9.class)) {
                int i14 = to9Var3.b;
                if (TLObject.hasFlag(i14, 8192)) {
                    int spanStart5 = spanned3.getSpanStart(to9Var3);
                    int spanEnd2 = spanned3.getSpanEnd(to9Var3);
                    if (spanStart5 >= 0 && spanEnd2 > spanStart5) {
                        if (l86Var == null) {
                            l86Var = new l86(true);
                            i2 = 0;
                            l86Var.n = false;
                        } else {
                            i2 = 0;
                        }
                        l86Var.d(this.b, spanStart5, 0.0f);
                        if (TLObject.hasFlag(i14, 4096)) {
                            i3 = -hl.M(6.0f);
                        } else if (TLObject.hasFlag(i14, 2048)) {
                            i3 = hl.M(2.0f);
                        } else {
                            i3 = i2;
                        }
                        if (i3 != 0) {
                            if (i3 > 0) {
                                f3 = 5.0f;
                            } else {
                                f3 = -2.0f;
                            }
                            i4 = i3 + hl.M(f3);
                        } else {
                            i4 = i2;
                        }
                        l86Var.o = i4;
                        this.b.getSelectionPath(spanStart5, spanEnd2, l86Var);
                    }
                }
            }
            if (l86Var != null) {
                l86Var.n = true;
                this.G = l86Var;
            }
        }
    }

    public static rc0 s(Spanned spanned, int i, int i2, TextPaint textPaint) {
        int[] iArr;
        vn9[] vn9VarArr;
        vn9 vn9Var;
        int i3;
        int i4;
        ?? obj = new Object();
        int i5 = i2 - i;
        if (i5 > 0) {
            hm[] hmVarArr = (hm[]) spanned.getSpans(i, i2, hm.class);
            yv3[] yv3VarArr = (yv3[]) spanned.getSpans(i, i2, yv3.class);
            if (hmVarArr.length == 0 && yv3VarArr.length == 0) {
                iArr = null;
            } else {
                iArr = new int[i5];
            }
            int length = hmVarArr.length;
            int i6 = 0;
            while (i6 < length) {
                int i7 = i6;
                hm hmVar = hmVarArr[i7];
                int spanStart = spanned.getSpanStart(hmVar);
                int min = Math.min(i2, spanned.getSpanEnd(hmVar));
                if (spanStart >= i && spanStart < i2 && min > spanStart) {
                    int i8 = spanStart - i;
                    iArr[i8] = Math.max(iArr[i8], min);
                    i4 = i7;
                    obj.c = Math.max(obj.c, hmVar.getSize(textPaint, spanned, spanStart, min, null) + 1);
                } else {
                    i4 = i7;
                }
                i6 = i4 + 1;
            }
            for (yv3 yv3Var : yv3VarArr) {
                int spanStart2 = spanned.getSpanStart(yv3Var);
                int min2 = Math.min(i2, spanned.getSpanEnd(yv3Var));
                if (spanStart2 >= i && spanStart2 < i2 && min2 > spanStart2) {
                    int i9 = spanStart2 - i;
                    iArr[i9] = Math.max(iArr[i9], min2);
                    obj.c = Math.max(obj.c, yv3Var.getSize(textPaint, spanned, spanStart2, min2, null));
                }
            }
            vn9[] vn9VarArr2 = (vn9[]) spanned.getSpans(i, i2, vn9.class);
            if (vn9VarArr2.length > 0) {
                vn9VarArr = null;
                for (vn9 vn9Var2 : vn9VarArr2) {
                    int spanStart3 = spanned.getSpanStart(vn9Var2);
                    if (vn9Var2.a.a.s > 0 && spanStart3 >= i && spanStart3 < i2) {
                        if (vn9VarArr == null) {
                            vn9VarArr = new vn9[i5];
                        }
                        vn9VarArr[spanStart3 - i] = vn9Var2;
                    }
                }
            } else {
                vn9VarArr = null;
            }
            if (iArr != null || vn9VarArr != null) {
                int i10 = i;
                while (i10 < i2) {
                    int i11 = i10 - i;
                    if (vn9VarArr == null) {
                        vn9Var = null;
                    } else {
                        vn9Var = vn9VarArr[i11];
                    }
                    if (vn9Var != null) {
                        tn9 tn9Var = vn9Var.a;
                        vo9 vo9Var = tn9Var.a;
                        vo9 vo9Var2 = tn9Var.a;
                        if (vo9Var.b.getText() instanceof Spanned) {
                            Spanned spanned2 = (Spanned) vo9Var2.b.getText();
                            rc0 s = s(spanned2, 0, spanned2.length(), vo9Var2.b.getPaint());
                            obj.a += s.a;
                            obj.b = Math.max(1, s.b) + obj.b;
                            obj.c = Math.max(obj.c, s.c);
                            i10 = Math.min(i2, spanned.getSpanEnd(vn9Var));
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
        wo9 wo9Var = this.a;
        boolean D = wo9Var.D();
        TextPaint textPaint = wo9Var.w;
        if (D) {
            i = xrb.Wc;
        } else {
            i = xrb.Vc;
        }
        int v0 = xrb.v0(i, wo9Var.D);
        textPaint.setColor(v0);
        if (wo9Var.D()) {
            i2 = xrb.Yc;
        } else {
            i2 = xrb.Xc;
        }
        textPaint.linkColor = xrb.v0(i2, wo9Var.D);
        l86 l86Var = this.G;
        if (l86Var != null) {
            if (U == null) {
                Paint paint = new Paint(1);
                U = paint;
                paint.setPathEffect(l86.c());
            }
            U.setColor((wo9Var.y.h() & 16777215) | 855638016);
            canvas.drawPath(l86Var, U);
        }
        if (view != null) {
            view2 = view;
        } else {
            view2 = this.T;
        }
        s86 s86Var = this.J;
        if (s86Var != null && s86Var.g(canvas) && view2 != null) {
            view2.invalidate();
        }
        StaticLayout staticLayout = this.b;
        AtomicReference atomicReference = this.E;
        ArrayList arrayList = this.x;
        hta.h(view2, false, v0, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        StaticLayout staticLayout2 = this.b;
        rta.a(canvas, staticLayout2);
        if (!wo9Var.E()) {
            hm.drawAnimatedEmojis(canvas, this.b, this.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
        }
        float f = wo9Var.V;
        if (f > 0.0f) {
            a77 a77Var = wo9Var.b;
            if (!wo9Var.O && (a77Var == null || !ef7.s1(wo9Var.a).j4.z(a77Var))) {
                z = false;
            } else {
                z = true;
            }
            if (this.I == null) {
                dd6 dd6Var = new dd6();
                this.I = dd6Var;
                dd6Var.D = true;
                l86 l86Var2 = new l86(true);
                this.H = l86Var2;
                l86Var2.c = true;
                this.I.l(l86Var2);
                this.I.j(5.0f);
                this.I.b = -1L;
                this.H.reset();
                this.H.d(staticLayout2, 0, 0.0f);
                this.H.n = false;
                staticLayout2.getSelectionPath(0, staticLayout2.getText().length(), this.H);
                l86 l86Var3 = this.H;
                l86Var3.n = true;
                l86Var3.a();
                this.I.k();
            }
            dd6 dd6Var2 = this.I;
            if (z) {
                if (dd6Var2.d() || this.I.c()) {
                    dd6 dd6Var3 = this.I;
                    dd6Var3.b = -1L;
                    dd6Var3.c = -1L;
                }
            } else if (!dd6Var2.d() && !this.I.c()) {
                this.I.a();
            }
            if (wo9Var.D()) {
                i3 = xrb.Yc;
            } else {
                i3 = xrb.Xc;
            }
            int v02 = xrb.v0(i3, wo9Var.D);
            this.I.g(xrb.p1(0.05f, v02), xrb.p1(0.15f, v02), xrb.p1(0.1f, v02), xrb.p1(0.3f, v02));
            this.I.setAlpha((int) (f * 255.0f));
            this.I.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean e(vn9 vn9Var, float f, float f2) {
        float M = hl.M(8.0f);
        RectF rectF = vn9Var.c;
        if (f < rectF.left - M || f >= rectF.right + M || f2 < rectF.top - M || f2 >= rectF.bottom + M) {
            StaticLayout staticLayout = this.b;
            vn9 vn9Var2 = null;
            if (staticLayout.getText() instanceof Spanned) {
                Spanned spanned = (Spanned) staticLayout.getText();
                vn9[] vn9VarArr = (vn9[]) spanned.getSpans(0, spanned.length(), vn9.class);
                if (vn9VarArr.length == 1) {
                    int spanStart = spanned.getSpanStart(vn9VarArr[0]);
                    int spanEnd = spanned.getSpanEnd(vn9VarArr[0]);
                    int i = 0;
                    while (true) {
                        if (i < spanned.length()) {
                            if ((i < spanStart || i >= spanEnd) && !Character.isWhitespace(spanned.charAt(i))) {
                                break;
                            }
                            i++;
                        } else {
                            vn9Var2 = vn9VarArr[0];
                            break;
                        }
                    }
                }
            }
            if (vn9Var != vn9Var2 || !this.S.contains(f, f2)) {
                return false;
            }
        }
        return true;
    }

    public final void f() {
        j99 j99Var = this.K;
        if (j99Var != null) {
            hl.r(j99Var);
            this.K = null;
        }
    }

    public final void g(android.text.style.CharacterStyle r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vo9.g(android.text.style.CharacterStyle, boolean):void");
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
            hm.release((View) null, this.F);
            this.F = null;
            s86 s86Var = this.J;
            if (s86Var != null) {
                s86Var.c = null;
            }
            vn9[] p = p();
            if (p != null) {
                for (vn9 vn9Var : p) {
                    View view3 = this.T;
                    vn9Var.h = null;
                    vn9Var.a.a.h(view3);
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
            this.F = hm.update(0, view, z, this.F, this.b);
            s86 s86Var = this.J;
            if (s86Var != null) {
                s86Var.c = this.T;
            }
            vn9[] p = p();
            if (p != null) {
                for (vn9 vn9Var : p) {
                    vn9Var.a(this.T);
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
        wo9 wo9Var = this.a;
        boolean D = wo9Var.D();
        TextPaint textPaint = wo9Var.w;
        if (D) {
            i2 = xrb.Wc;
        } else {
            i2 = xrb.Vc;
        }
        int v0 = xrb.v0(i2, wo9Var.D);
        textPaint.setColor(v0);
        if (wo9Var.D()) {
            i3 = xrb.Yc;
        } else {
            i3 = xrb.Xc;
        }
        textPaint.linkColor = xrb.v0(i3, wo9Var.D);
        gl7.b(canvas, this.b, i, f, new bf(this, this.T, v0, (byte) 14));
        canvas.restore();
    }

    public final int n() {
        if (this.r) {
            return 0;
        }
        return this.f;
    }

    public final boolean o(CharacterStyle characterStyle, kn9 kn9Var) {
        StaticLayout staticLayout = this.b;
        if (staticLayout.getText() instanceof Spanned) {
            Spanned spanned = (Spanned) staticLayout.getText();
            int spanStart = spanned.getSpanStart(characterStyle);
            int spanEnd = spanned.getSpanEnd(characterStyle);
            if (spanStart >= 0 && spanEnd > spanStart) {
                kn9Var.a = staticLayout;
                kn9Var.b = spanStart;
                kn9Var.c = spanEnd;
                kn9Var.d = staticLayout.getWidth();
                return true;
            }
            return false;
        }
        return false;
    }

    public final vn9[] p() {
        StaticLayout staticLayout = this.b;
        if (!(staticLayout.getText() instanceof Spanned)) {
            return null;
        }
        Spanned spanned = (Spanned) staticLayout.getText();
        return (vn9[]) spanned.getSpans(0, spanned.length(), vn9.class);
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
        to9 to9Var;
        to9 to9Var2;
        int spanEnd;
        to9 to9Var3;
        int spanStart;
        int actionMasked = motionEvent.getActionMasked();
        int n = n() + ((int) motionEvent.getX());
        int y = (int) motionEvent.getY();
        ArrayList arrayList = this.x;
        wo9 wo9Var = this.a;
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
                hta htaVar = (hta) obj;
                if (htaVar.getBounds().contains(n, y)) {
                    this.M = htaVar;
                    return true;
                }
            }
            vn9[] p = p();
            if (p != null) {
                for (vn9 vn9Var : p) {
                    if (e(vn9Var, n, y)) {
                        tn9 tn9Var = vn9Var.a;
                        if (tn9Var.b) {
                            return true;
                        }
                        this.R = vn9Var;
                        this.L = false;
                        tn9Var.m(true);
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
                        w86 w86Var = new w86(this.N, wo9Var.D, f, y, 0);
                        l86 b = w86Var.b();
                        b.d(staticLayout, this.O, 0.0f);
                        staticLayout.getSelectionPath(this.O, this.P, b);
                        s86 s86Var = this.J;
                        if (s86Var == null) {
                            s86Var = new s86(this.T);
                            this.J = s86Var;
                        }
                        s86Var.a(w86Var, null);
                        View view2 = this.T;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        u();
                        return true;
                    }
                    to9[] to9VarArr = (to9[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, to9.class);
                    if (to9VarArr != null) {
                        int length = to9VarArr.length;
                        int i3 = 0;
                        while (i3 < length) {
                            z2 = z3;
                            to9Var = to9VarArr[i3];
                            if (TLObject.hasFlag(to9Var.b, 256)) {
                                break;
                            }
                            i3++;
                            z3 = z2;
                        }
                    }
                    z2 = z3;
                    to9Var = null;
                    if (to9Var != null) {
                        int spanStart2 = spannable.getSpanStart(to9Var);
                        int spanEnd2 = spannable.getSpanEnd(to9Var);
                        while (spanStart2 > 0) {
                            int i4 = spanStart2 - 1;
                            to9[] to9VarArr2 = (to9[]) spannable.getSpans(i4, i4, to9.class);
                            int length2 = to9VarArr2.length;
                            int i5 = i;
                            while (true) {
                                if (i5 < length2) {
                                    to9Var3 = to9VarArr2[i5];
                                    if (TLObject.hasFlag(to9Var3.b, 256)) {
                                        break;
                                    }
                                    i5++;
                                } else {
                                    to9Var3 = null;
                                    break;
                                }
                            }
                            if (to9Var3 == null || (spanStart = spannable.getSpanStart(to9Var3)) >= spanStart2) {
                                break;
                            }
                            spanStart2 = spanStart;
                            i = 0;
                        }
                        while (spanEnd2 < spannable.length()) {
                            to9[] to9VarArr3 = (to9[]) spannable.getSpans(spanEnd2, spanEnd2, to9.class);
                            int length3 = to9VarArr3.length;
                            int i6 = 0;
                            while (true) {
                                if (i6 < length3) {
                                    to9Var2 = to9VarArr3[i6];
                                    if (TLObject.hasFlag(to9Var2.b, 256)) {
                                        break;
                                    }
                                    i6++;
                                } else {
                                    to9Var2 = null;
                                    break;
                                }
                            }
                            if (to9Var2 == null || (spanEnd = spannable.getSpanEnd(to9Var2)) <= spanEnd2) {
                                break;
                            }
                            spanEnd2 = spanEnd;
                        }
                        this.N = to9Var;
                        this.O = spanStart2;
                        this.P = spanEnd2;
                        this.L = false;
                        w86 w86Var2 = new w86(to9Var, wo9Var.D, f, y, 0);
                        l86 b2 = w86Var2.b();
                        b2.d(staticLayout, spanStart2, 0.0f);
                        staticLayout.getSelectionPath(spanStart2, spanEnd2, b2);
                        s86 s86Var2 = this.J;
                        if (s86Var2 == null) {
                            s86Var2 = new s86(this.T);
                            this.J = s86Var2;
                        }
                        s86Var2.a(w86Var2, null);
                        View view3 = this.T;
                        if (view3 != null) {
                            view3.invalidate();
                        }
                        u();
                        return z2;
                    }
                    hm[] hmVarArr = (hm[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, hm.class);
                    if (hmVarArr != null && hmVarArr.length > 0) {
                        this.Q = hmVarArr[0];
                        return z2;
                    }
                }
            }
            return false;
        } else if (actionMasked == 2) {
            vn9 vn9Var2 = this.R;
            if (vn9Var2 != null) {
                if (e(vn9Var2, n, y)) {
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
                vn9 vn9Var3 = this.R;
                this.R = null;
                vn9Var3.a.m(false);
                if (!this.L) {
                    View view4 = this.T;
                    if (view4 != null) {
                        view4.playSoundEffect(0);
                    }
                    fc2 fc2Var = wo9Var.E;
                    zb2 zb2Var = wo9Var.F;
                    if (fc2Var != null && zb2Var != null) {
                        zb2Var.I0(fc2Var, vn9Var3.b);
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
                this.M.q = new uo9(this, view5, wo9Var);
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj2 = arrayList.get(i7);
                    i7++;
                    ((hta) obj2).k(n, y, sqrt, false);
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
                s86 s86Var3 = this.J;
                if (s86Var3 != null) {
                    s86Var3.e(true);
                }
                this.N = null;
                this.L = false;
                return true;
            } else {
                hm hmVar = this.Q;
                if (hmVar == null) {
                    return false;
                }
                this.Q = null;
                fc2 fc2Var2 = wo9Var.E;
                zb2 zb2Var2 = wo9Var.F;
                if (fc2Var2 != null && zb2Var2 != null) {
                    View view6 = this.T;
                    if (view6 != null) {
                        view6.playSoundEffect(0);
                    }
                    zb2Var2.A1(hmVar);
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
                s86 s86Var4 = this.J;
                if (s86Var4 != null) {
                    s86Var4.e(true);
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
        j99 j99Var = new j99(this, (byte) 14);
        this.K = j99Var;
        hl.e3(j99Var, ViewConfiguration.getLongPressTimeout());
    }

    public vo9(wo9 wo9Var, SpannableStringBuilder spannableStringBuilder, int i, Layout.Alignment alignment) {
        this(wo9Var, spannableStringBuilder, i, alignment, 1.0f);
    }

    public vo9(wo9 wo9Var, SpannableStringBuilder spannableStringBuilder, int i) {
        this(wo9Var, spannableStringBuilder, i, Layout.Alignment.ALIGN_NORMAL);
    }
}
