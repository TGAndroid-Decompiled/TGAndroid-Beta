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
public final class on9 implements apb, glb {
    public static Paint U;
    public final AtomicReference E;
    public cm F;
    public final i76 G;
    public i76 H;
    public zb6 I;
    public p76 J;
    public d89 K;
    public boolean L;
    public zra M;
    public CharacterStyle N;
    public int O;
    public int P;
    public gm Q;
    public om9 R;
    public final RectF S;
    public View T;
    public final pn9 a;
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

    public on9(pn9 pn9Var, CharSequence charSequence, int i, Layout.Alignment alignment, float f) {
        Paint.FontMetricsInt fontMetricsInt;
        boolean z;
        float f2;
        mn9[] mn9VarArr;
        int i2;
        int i3;
        int i4;
        float f3;
        mn9[] mn9VarArr2;
        om9[] om9VarArr;
        boolean z2;
        TextPaint textPaint;
        int i5;
        vv3[] vv3VarArr;
        mn9[] mn9VarArr3;
        this.x = new ArrayList();
        this.y = new Stack();
        this.E = new AtomicReference();
        this.S = new RectF();
        this.a = pn9Var;
        TextPaint textPaint2 = pn9Var.w;
        Paint.FontMetricsInt fontMetricsInt2 = textPaint2.getFontMetricsInt();
        boolean z3 = true;
        boolean z4 = false;
        if (km8.A(charSequence)) {
            for (mn9 mn9Var : (mn9[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), mn9.class)) {
                int i6 = mn9Var.b & 15;
                if (i6 >= 1 && i6 <= 6) {
                    TextPaint textPaint3 = new TextPaint(textPaint2);
                    mn9Var.a(textPaint3);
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
        CharSequence n = yv3.n(charSequence, fontMetricsInt, false, null, 0, f2, 0);
        if (n instanceof Spanned) {
            Spanned spanned = (Spanned) n;
            if (((gm[]) spanned.getSpans(0, spanned.length(), gm.class)).length != 0 || ((vv3[]) spanned.getSpans(0, spanned.length(), vv3.class)).length != 0 || ((om9[]) spanned.getSpans(0, spanned.length(), om9.class)).length != 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(n);
                for (gm gmVar : (gm[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), gm.class)) {
                    gmVar.setPreserveFontMetrics(true);
                }
                for (vv3 vv3Var : (vv3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), vv3.class)) {
                    vv3Var.e = true;
                }
                for (om9 om9Var : (om9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), om9.class)) {
                    if (om9Var.a.a.s > 0) {
                        om9Var.e = true;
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
                        gm[] gmVarArr = (gm[]) spannableStringBuilder.getSpans(i7, indexOf, gm.class);
                        int length = gmVarArr.length;
                        int i9 = 0;
                        while (i9 < length) {
                            gm gmVar2 = gmVarArr[i9];
                            TextPaint textPaint4 = textPaint2;
                            int spanStart = spannableStringBuilder.getSpanStart(gmVar2);
                            if (spanStart >= i7 && spanStart < indexOf) {
                                gmVar2.setMinimumLineHeight(i5);
                            }
                            i9++;
                            textPaint2 = textPaint4;
                        }
                        textPaint = textPaint2;
                        for (vv3 vv3Var2 : (vv3[]) spannableStringBuilder.getSpans(i7, indexOf, vv3.class)) {
                            int spanStart2 = spannableStringBuilder.getSpanStart(vv3Var2);
                            if (spanStart2 >= i7 && spanStart2 < indexOf) {
                                vv3Var2.f = i5;
                            }
                        }
                        om9[] om9VarArr2 = (om9[]) spannableStringBuilder.getSpans(i7, indexOf, om9.class);
                        int length2 = om9VarArr2.length;
                        int i10 = 0;
                        while (i10 < length2) {
                            om9 om9Var2 = om9VarArr2[i10];
                            int spanStart3 = spannableStringBuilder.getSpanStart(om9Var2);
                            om9[] om9VarArr3 = om9VarArr2;
                            if (om9Var2.a.a.s > 0 && spanStart3 >= i7 && spanStart3 < indexOf) {
                                om9Var2.f = i5;
                            }
                            i10++;
                            om9VarArr2 = om9VarArr3;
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
        int d = uo9.d(n);
        this.s = d;
        if (d == 0 && (n instanceof Spanned)) {
            Spanned spanned2 = (Spanned) n;
            om9[] om9VarArr4 = (om9[]) spanned2.getSpans(0, n.length(), om9.class);
            if (om9VarArr4.length > 0) {
                Arrays.sort(om9VarArr4, new kb2(spanned2, (byte) 2));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(n);
                int length3 = om9VarArr4.length;
                int i11 = 0;
                while (true) {
                    if (i11 < length3) {
                        om9 om9Var3 = om9VarArr4[i11];
                        int spanStart4 = spanned2.getSpanStart(om9Var3);
                        int spanEnd = spanned2.getSpanEnd(om9Var3);
                        if (spanStart4 < 0 || spanEnd <= spanStart4) {
                            break;
                        }
                        on9 on9Var = om9Var3.a.a;
                        if (on9Var.s == 0) {
                            break;
                        }
                        spannableStringBuilder2.replace(spanStart4, spanEnd, on9Var.b.getText());
                        i11++;
                    } else {
                        this.s = uo9.d(spannableStringBuilder2);
                        break;
                    }
                }
            }
        }
        if (this.s > 0 && (n instanceof Spanned)) {
            for (mn9 mn9Var2 : (mn9[]) ((Spanned) n).getSpans(0, n.length(), mn9.class)) {
                if ((mn9Var2.b & 15) == 14) {
                    mn9Var2.d = true;
                }
            }
        }
        if (n instanceof Spanned) {
            mn9[] mn9VarArr4 = (mn9[]) ((Spanned) n).getSpans(0, n.length(), mn9.class);
            int length4 = mn9VarArr4.length;
            for (int i12 = 0; i12 < length4 && (mn9VarArr4[i12].b & 15) == 0; i12++) {
            }
        }
        this.b = y57.f5(f, 0.0f, i, alignment, pn9Var.w, n, false);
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
        i76 i76Var = null;
        zra.c(null, this.b, this.y, this.x);
        if (this.b.getText() instanceof Spanned) {
            Spanned spanned3 = (Spanned) this.b.getText();
            for (mn9 mn9Var3 : (mn9[]) spanned3.getSpans(0, spanned3.length(), mn9.class)) {
                int i14 = mn9Var3.b;
                if (TLObject.hasFlag(i14, 8192)) {
                    int spanStart5 = spanned3.getSpanStart(mn9Var3);
                    int spanEnd2 = spanned3.getSpanEnd(mn9Var3);
                    if (spanStart5 >= 0 && spanEnd2 > spanStart5) {
                        if (i76Var == null) {
                            i76Var = new i76(true);
                            i2 = 0;
                            i76Var.n = false;
                        } else {
                            i2 = 0;
                        }
                        i76Var.d(this.b, spanStart5, 0.0f);
                        if (TLObject.hasFlag(i14, 4096)) {
                            i3 = -gl.M(6.0f);
                        } else if (TLObject.hasFlag(i14, 2048)) {
                            i3 = gl.M(2.0f);
                        } else {
                            i3 = i2;
                        }
                        if (i3 != 0) {
                            if (i3 > 0) {
                                f3 = 5.0f;
                            } else {
                                f3 = -2.0f;
                            }
                            i4 = i3 + gl.M(f3);
                        } else {
                            i4 = i2;
                        }
                        i76Var.o = i4;
                        this.b.getSelectionPath(spanStart5, spanEnd2, i76Var);
                    }
                }
            }
            if (i76Var != null) {
                i76Var.n = true;
                this.G = i76Var;
            }
        }
    }

    public static rc0 s(Spanned spanned, int i, int i2, TextPaint textPaint) {
        int[] iArr;
        om9[] om9VarArr;
        om9 om9Var;
        int i3;
        int i4;
        ?? obj = new Object();
        int i5 = i2 - i;
        if (i5 > 0) {
            gm[] gmVarArr = (gm[]) spanned.getSpans(i, i2, gm.class);
            vv3[] vv3VarArr = (vv3[]) spanned.getSpans(i, i2, vv3.class);
            if (gmVarArr.length == 0 && vv3VarArr.length == 0) {
                iArr = null;
            } else {
                iArr = new int[i5];
            }
            int length = gmVarArr.length;
            int i6 = 0;
            while (i6 < length) {
                int i7 = i6;
                gm gmVar = gmVarArr[i7];
                int spanStart = spanned.getSpanStart(gmVar);
                int min = Math.min(i2, spanned.getSpanEnd(gmVar));
                if (spanStart >= i && spanStart < i2 && min > spanStart) {
                    int i8 = spanStart - i;
                    iArr[i8] = Math.max(iArr[i8], min);
                    i4 = i7;
                    obj.c = Math.max(obj.c, gmVar.getSize(textPaint, spanned, spanStart, min, null) + 1);
                } else {
                    i4 = i7;
                }
                i6 = i4 + 1;
            }
            for (vv3 vv3Var : vv3VarArr) {
                int spanStart2 = spanned.getSpanStart(vv3Var);
                int min2 = Math.min(i2, spanned.getSpanEnd(vv3Var));
                if (spanStart2 >= i && spanStart2 < i2 && min2 > spanStart2) {
                    int i9 = spanStart2 - i;
                    iArr[i9] = Math.max(iArr[i9], min2);
                    obj.c = Math.max(obj.c, vv3Var.getSize(textPaint, spanned, spanStart2, min2, null));
                }
            }
            om9[] om9VarArr2 = (om9[]) spanned.getSpans(i, i2, om9.class);
            if (om9VarArr2.length > 0) {
                om9VarArr = null;
                for (om9 om9Var2 : om9VarArr2) {
                    int spanStart3 = spanned.getSpanStart(om9Var2);
                    if (om9Var2.a.a.s > 0 && spanStart3 >= i && spanStart3 < i2) {
                        if (om9VarArr == null) {
                            om9VarArr = new om9[i5];
                        }
                        om9VarArr[spanStart3 - i] = om9Var2;
                    }
                }
            } else {
                om9VarArr = null;
            }
            if (iArr != null || om9VarArr != null) {
                int i10 = i;
                while (i10 < i2) {
                    int i11 = i10 - i;
                    if (om9VarArr == null) {
                        om9Var = null;
                    } else {
                        om9Var = om9VarArr[i11];
                    }
                    if (om9Var != null) {
                        mm9 mm9Var = om9Var.a;
                        on9 on9Var = mm9Var.a;
                        on9 on9Var2 = mm9Var.a;
                        if (on9Var.b.getText() instanceof Spanned) {
                            Spanned spanned2 = (Spanned) on9Var2.b.getText();
                            rc0 s = s(spanned2, 0, spanned2.length(), on9Var2.b.getPaint());
                            obj.a += s.a;
                            obj.b = Math.max(1, s.b) + obj.b;
                            obj.c = Math.max(obj.c, s.c);
                            i10 = Math.min(i2, spanned.getSpanEnd(om9Var));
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
        pn9 pn9Var = this.a;
        boolean D = pn9Var.D();
        TextPaint textPaint = pn9Var.w;
        if (D) {
            i = pqb.Wc;
        } else {
            i = pqb.Vc;
        }
        int v0 = pqb.v0(i, pn9Var.D);
        textPaint.setColor(v0);
        if (pn9Var.D()) {
            i2 = pqb.Yc;
        } else {
            i2 = pqb.Xc;
        }
        textPaint.linkColor = pqb.v0(i2, pn9Var.D);
        i76 i76Var = this.G;
        if (i76Var != null) {
            if (U == null) {
                Paint paint = new Paint(1);
                U = paint;
                paint.setPathEffect(i76.c());
            }
            U.setColor((pn9Var.y.h() & 16777215) | 855638016);
            canvas.drawPath(i76Var, U);
        }
        if (view != null) {
            view2 = view;
        } else {
            view2 = this.T;
        }
        p76 p76Var = this.J;
        if (p76Var != null && p76Var.g(canvas) && view2 != null) {
            view2.invalidate();
        }
        StaticLayout staticLayout = this.b;
        AtomicReference atomicReference = this.E;
        ArrayList arrayList = this.x;
        zra.h(view2, false, v0, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        StaticLayout staticLayout2 = this.b;
        jsa.a(canvas, staticLayout2);
        if (!pn9Var.E()) {
            gm.drawAnimatedEmojis(canvas, this.b, this.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
        }
        float f = pn9Var.V;
        if (f > 0.0f) {
            y57 y57Var = pn9Var.b;
            if (!pn9Var.O && (y57Var == null || !ce7.s1(pn9Var.a).j4.z(y57Var))) {
                z = false;
            } else {
                z = true;
            }
            if (this.I == null) {
                zb6 zb6Var = new zb6();
                this.I = zb6Var;
                zb6Var.D = true;
                i76 i76Var2 = new i76(true);
                this.H = i76Var2;
                i76Var2.c = true;
                this.I.l(i76Var2);
                this.I.j(5.0f);
                this.I.b = -1L;
                this.H.reset();
                this.H.d(staticLayout2, 0, 0.0f);
                this.H.n = false;
                staticLayout2.getSelectionPath(0, staticLayout2.getText().length(), this.H);
                i76 i76Var3 = this.H;
                i76Var3.n = true;
                i76Var3.a();
                this.I.k();
            }
            zb6 zb6Var2 = this.I;
            if (z) {
                if (zb6Var2.d() || this.I.c()) {
                    zb6 zb6Var3 = this.I;
                    zb6Var3.b = -1L;
                    zb6Var3.c = -1L;
                }
            } else if (!zb6Var2.d() && !this.I.c()) {
                this.I.a();
            }
            if (pn9Var.D()) {
                i3 = pqb.Yc;
            } else {
                i3 = pqb.Xc;
            }
            int v02 = pqb.v0(i3, pn9Var.D);
            this.I.g(pqb.p1(0.05f, v02), pqb.p1(0.15f, v02), pqb.p1(0.1f, v02), pqb.p1(0.3f, v02));
            this.I.setAlpha((int) (f * 255.0f));
            this.I.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean e(om9 om9Var, float f, float f2) {
        float M = gl.M(8.0f);
        RectF rectF = om9Var.c;
        if (f < rectF.left - M || f >= rectF.right + M || f2 < rectF.top - M || f2 >= rectF.bottom + M) {
            StaticLayout staticLayout = this.b;
            om9 om9Var2 = null;
            if (staticLayout.getText() instanceof Spanned) {
                Spanned spanned = (Spanned) staticLayout.getText();
                om9[] om9VarArr = (om9[]) spanned.getSpans(0, spanned.length(), om9.class);
                if (om9VarArr.length == 1) {
                    int spanStart = spanned.getSpanStart(om9VarArr[0]);
                    int spanEnd = spanned.getSpanEnd(om9VarArr[0]);
                    int i = 0;
                    while (true) {
                        if (i < spanned.length()) {
                            if ((i < spanStart || i >= spanEnd) && !Character.isWhitespace(spanned.charAt(i))) {
                                break;
                            }
                            i++;
                        } else {
                            om9Var2 = om9VarArr[0];
                            break;
                        }
                    }
                }
            }
            if (om9Var != om9Var2 || !this.S.contains(f, f2)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final void f(View view) {
        View view2 = this.T;
        if (view2 == view && view2 != null) {
            this.T = null;
            gm.release((View) null, this.F);
            this.F = null;
            p76 p76Var = this.J;
            if (p76Var != null) {
                p76Var.c = null;
            }
            om9[] p = p();
            if (p != null) {
                for (om9 om9Var : p) {
                    View view3 = this.T;
                    om9Var.h = null;
                    om9Var.a.a.f(view3);
                }
            }
        }
    }

    @Override
    public final void g(int i) {
        this.e = i;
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
    public final void h(int i) {
        this.d = i;
    }

    @Override
    public final void i(View view) {
        boolean z;
        View view2 = this.T;
        if (view != view2) {
            if (view2 != null) {
                f(view2);
            }
            this.T = view;
            if (this.a.v && !this.w) {
                z = true;
            } else {
                z = false;
            }
            this.F = gm.update(0, view, z, this.F, this.b);
            p76 p76Var = this.J;
            if (p76Var != null) {
                p76Var.c = this.T;
            }
            om9[] p = p();
            if (p != null) {
                for (om9 om9Var : p) {
                    om9Var.a(this.T);
                }
            }
        }
    }

    @Override
    public final void j(int i) {
        this.c = i;
    }

    public final void k() {
        d89 d89Var = this.K;
        if (d89Var != null) {
            gl.r(d89Var);
            this.K = null;
        }
    }

    public final void l(android.text.style.CharacterStyle r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.on9.l(android.text.style.CharacterStyle, boolean):void");
    }

    public final void m(Canvas canvas, int i, float f) {
        int i2;
        int i3;
        canvas.save();
        canvas.translate(-n(), 0.0f);
        pn9 pn9Var = this.a;
        boolean D = pn9Var.D();
        TextPaint textPaint = pn9Var.w;
        if (D) {
            i2 = pqb.Wc;
        } else {
            i2 = pqb.Vc;
        }
        int v0 = pqb.v0(i2, pn9Var.D);
        textPaint.setColor(v0);
        if (pn9Var.D()) {
            i3 = pqb.Yc;
        } else {
            i3 = pqb.Xc;
        }
        textPaint.linkColor = pqb.v0(i3, pn9Var.D);
        ek7.b(canvas, this.b, i, f, new af(this, this.T, v0, (byte) 14));
        canvas.restore();
    }

    public final int n() {
        if (this.r) {
            return 0;
        }
        return this.f;
    }

    public final boolean o(CharacterStyle characterStyle, dm9 dm9Var) {
        StaticLayout staticLayout = this.b;
        if (staticLayout.getText() instanceof Spanned) {
            Spanned spanned = (Spanned) staticLayout.getText();
            int spanStart = spanned.getSpanStart(characterStyle);
            int spanEnd = spanned.getSpanEnd(characterStyle);
            if (spanStart >= 0 && spanEnd > spanStart) {
                dm9Var.a = staticLayout;
                dm9Var.b = spanStart;
                dm9Var.c = spanEnd;
                dm9Var.d = staticLayout.getWidth();
                return true;
            }
            return false;
        }
        return false;
    }

    public final om9[] p() {
        StaticLayout staticLayout = this.b;
        if (!(staticLayout.getText() instanceof Spanned)) {
            return null;
        }
        Spanned spanned = (Spanned) staticLayout.getText();
        return (om9[]) spanned.getSpans(0, spanned.length(), om9.class);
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
        mn9 mn9Var;
        mn9 mn9Var2;
        int spanEnd;
        mn9 mn9Var3;
        int spanStart;
        int actionMasked = motionEvent.getActionMasked();
        int n = n() + ((int) motionEvent.getX());
        int y = (int) motionEvent.getY();
        ArrayList arrayList = this.x;
        pn9 pn9Var = this.a;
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
                zra zraVar = (zra) obj;
                if (zraVar.getBounds().contains(n, y)) {
                    this.M = zraVar;
                    return true;
                }
            }
            om9[] p = p();
            if (p != null) {
                for (om9 om9Var : p) {
                    if (e(om9Var, n, y)) {
                        mm9 mm9Var = om9Var.a;
                        if (mm9Var.b) {
                            return true;
                        }
                        this.R = om9Var;
                        this.L = false;
                        mm9Var.m(true);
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
                        t76 t76Var = new t76(this.N, pn9Var.D, f, y, 0);
                        i76 b = t76Var.b();
                        b.d(staticLayout, this.O, 0.0f);
                        staticLayout.getSelectionPath(this.O, this.P, b);
                        p76 p76Var = this.J;
                        if (p76Var == null) {
                            p76Var = new p76(this.T);
                            this.J = p76Var;
                        }
                        p76Var.a(t76Var, null);
                        View view2 = this.T;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        u();
                        return true;
                    }
                    mn9[] mn9VarArr = (mn9[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, mn9.class);
                    if (mn9VarArr != null) {
                        int length = mn9VarArr.length;
                        int i3 = 0;
                        while (i3 < length) {
                            z2 = z3;
                            mn9Var = mn9VarArr[i3];
                            if (TLObject.hasFlag(mn9Var.b, 256)) {
                                break;
                            }
                            i3++;
                            z3 = z2;
                        }
                    }
                    z2 = z3;
                    mn9Var = null;
                    if (mn9Var != null) {
                        int spanStart2 = spannable.getSpanStart(mn9Var);
                        int spanEnd2 = spannable.getSpanEnd(mn9Var);
                        while (spanStart2 > 0) {
                            int i4 = spanStart2 - 1;
                            mn9[] mn9VarArr2 = (mn9[]) spannable.getSpans(i4, i4, mn9.class);
                            int length2 = mn9VarArr2.length;
                            int i5 = i;
                            while (true) {
                                if (i5 < length2) {
                                    mn9Var3 = mn9VarArr2[i5];
                                    if (TLObject.hasFlag(mn9Var3.b, 256)) {
                                        break;
                                    }
                                    i5++;
                                } else {
                                    mn9Var3 = null;
                                    break;
                                }
                            }
                            if (mn9Var3 == null || (spanStart = spannable.getSpanStart(mn9Var3)) >= spanStart2) {
                                break;
                            }
                            spanStart2 = spanStart;
                            i = 0;
                        }
                        while (spanEnd2 < spannable.length()) {
                            mn9[] mn9VarArr3 = (mn9[]) spannable.getSpans(spanEnd2, spanEnd2, mn9.class);
                            int length3 = mn9VarArr3.length;
                            int i6 = 0;
                            while (true) {
                                if (i6 < length3) {
                                    mn9Var2 = mn9VarArr3[i6];
                                    if (TLObject.hasFlag(mn9Var2.b, 256)) {
                                        break;
                                    }
                                    i6++;
                                } else {
                                    mn9Var2 = null;
                                    break;
                                }
                            }
                            if (mn9Var2 == null || (spanEnd = spannable.getSpanEnd(mn9Var2)) <= spanEnd2) {
                                break;
                            }
                            spanEnd2 = spanEnd;
                        }
                        this.N = mn9Var;
                        this.O = spanStart2;
                        this.P = spanEnd2;
                        this.L = false;
                        t76 t76Var2 = new t76(mn9Var, pn9Var.D, f, y, 0);
                        i76 b2 = t76Var2.b();
                        b2.d(staticLayout, spanStart2, 0.0f);
                        staticLayout.getSelectionPath(spanStart2, spanEnd2, b2);
                        p76 p76Var2 = this.J;
                        if (p76Var2 == null) {
                            p76Var2 = new p76(this.T);
                            this.J = p76Var2;
                        }
                        p76Var2.a(t76Var2, null);
                        View view3 = this.T;
                        if (view3 != null) {
                            view3.invalidate();
                        }
                        u();
                        return z2;
                    }
                    gm[] gmVarArr = (gm[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, gm.class);
                    if (gmVarArr != null && gmVarArr.length > 0) {
                        this.Q = gmVarArr[0];
                        return z2;
                    }
                }
            }
            return false;
        } else if (actionMasked == 2) {
            om9 om9Var2 = this.R;
            if (om9Var2 != null) {
                if (e(om9Var2, n, y)) {
                    return true;
                }
                k();
                this.R.a.m(false);
                this.R = null;
                this.L = false;
                return true;
            }
        } else if (actionMasked == 1) {
            if (this.R != null) {
                k();
                om9 om9Var3 = this.R;
                this.R = null;
                om9Var3.a.m(false);
                if (!this.L) {
                    View view4 = this.T;
                    if (view4 != null) {
                        view4.playSoundEffect(0);
                    }
                    ec2 ec2Var = pn9Var.E;
                    yb2 yb2Var = pn9Var.F;
                    if (ec2Var != null && yb2Var != null) {
                        yb2Var.I0(ec2Var, om9Var3.b);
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
                this.M.q = new nn9(this, view5, pn9Var);
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj2 = arrayList.get(i7);
                    i7++;
                    ((zra) obj2).k(n, y, sqrt, false);
                }
                if (view5 != null) {
                    view5.playSoundEffect(0);
                }
                this.M = null;
                return true;
            } else if (this.N != null) {
                k();
                if (!this.L) {
                    l(this.N, false);
                }
                p76 p76Var3 = this.J;
                if (p76Var3 != null) {
                    p76Var3.e(true);
                }
                this.N = null;
                this.L = false;
                return true;
            } else {
                gm gmVar = this.Q;
                if (gmVar == null) {
                    return false;
                }
                this.Q = null;
                ec2 ec2Var2 = pn9Var.E;
                yb2 yb2Var2 = pn9Var.F;
                if (ec2Var2 != null && yb2Var2 != null) {
                    View view6 = this.T;
                    if (view6 != null) {
                        view6.playSoundEffect(0);
                    }
                    yb2Var2.A1(gmVar);
                    return true;
                }
                return true;
            }
        } else if (actionMasked == 3) {
            this.M = null;
            this.Q = null;
            if (this.R != null) {
                k();
                this.R.a.m(false);
                this.R = null;
                this.L = false;
            }
            if (this.N != null) {
                k();
                p76 p76Var4 = this.J;
                if (p76Var4 != null) {
                    p76Var4.e(true);
                }
                this.N = null;
                this.L = false;
                return false;
            }
        }
        return false;
    }

    public final void u() {
        k();
        d89 d89Var = new d89(this, (byte) 14);
        this.K = d89Var;
        gl.e3(d89Var, ViewConfiguration.getLongPressTimeout());
    }

    public on9(pn9 pn9Var, SpannableStringBuilder spannableStringBuilder, int i, Layout.Alignment alignment) {
        this(pn9Var, spannableStringBuilder, i, alignment, 1.0f);
    }

    public on9(pn9 pn9Var, SpannableStringBuilder spannableStringBuilder, int i) {
        this(pn9Var, spannableStringBuilder, i, Layout.Alignment.ALIGN_NORMAL);
    }
}
