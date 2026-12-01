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
public final class vp9 implements lrb, rnb {
    public static Paint U;
    public final AtomicReference E;
    public cm F;
    public final j96 G;
    public j96 H;
    public ae6 I;
    public q96 J;
    public r89 K;
    public boolean L;
    public iua M;
    public CharacterStyle N;
    public int O;
    public int P;
    public gm Q;
    public vo9 R;
    public final RectF S;
    public View T;
    public final wp9 a;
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

    public vp9(wp9 wp9Var, CharSequence charSequence, int i, Layout.Alignment alignment, float f) {
        Paint.FontMetricsInt fontMetricsInt;
        boolean z;
        float f2;
        tp9[] tp9VarArr;
        int i2;
        int i3;
        int i4;
        float f3;
        tp9[] tp9VarArr2;
        vo9[] vo9VarArr;
        boolean z2;
        TextPaint textPaint;
        int i5;
        vw3[] vw3VarArr;
        tp9[] tp9VarArr3;
        this.x = new ArrayList();
        this.y = new Stack();
        this.E = new AtomicReference();
        this.S = new RectF();
        this.a = wp9Var;
        TextPaint textPaint2 = wp9Var.w;
        Paint.FontMetricsInt fontMetricsInt2 = textPaint2.getFontMetricsInt();
        boolean z3 = true;
        boolean z4 = false;
        if (vo8.A(charSequence)) {
            for (tp9 tp9Var : (tp9[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), tp9.class)) {
                int i6 = tp9Var.b & 15;
                if (i6 >= 1 && i6 <= 6) {
                    TextPaint textPaint3 = new TextPaint(textPaint2);
                    tp9Var.a(textPaint3);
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
        CharSequence n = yw3.n(charSequence, fontMetricsInt, false, null, 0, f2, 0);
        if (n instanceof Spanned) {
            Spanned spanned = (Spanned) n;
            if (((gm[]) spanned.getSpans(0, spanned.length(), gm.class)).length != 0 || ((vw3[]) spanned.getSpans(0, spanned.length(), vw3.class)).length != 0 || ((vo9[]) spanned.getSpans(0, spanned.length(), vo9.class)).length != 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(n);
                for (gm gmVar : (gm[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), gm.class)) {
                    gmVar.setPreserveFontMetrics(true);
                }
                for (vw3 vw3Var : (vw3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), vw3.class)) {
                    vw3Var.e = true;
                }
                for (vo9 vo9Var : (vo9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), vo9.class)) {
                    if (vo9Var.a.a.s > 0) {
                        vo9Var.e = true;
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
                    bd0 s = s(spannableStringBuilder, i7, indexOf, textPaint2);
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
                        for (vw3 vw3Var2 : (vw3[]) spannableStringBuilder.getSpans(i7, indexOf, vw3.class)) {
                            int spanStart2 = spannableStringBuilder.getSpanStart(vw3Var2);
                            if (spanStart2 >= i7 && spanStart2 < indexOf) {
                                vw3Var2.f = i5;
                            }
                        }
                        vo9[] vo9VarArr2 = (vo9[]) spannableStringBuilder.getSpans(i7, indexOf, vo9.class);
                        int length2 = vo9VarArr2.length;
                        int i10 = 0;
                        while (i10 < length2) {
                            vo9 vo9Var2 = vo9VarArr2[i10];
                            int spanStart3 = spannableStringBuilder.getSpanStart(vo9Var2);
                            vo9[] vo9VarArr3 = vo9VarArr2;
                            if (vo9Var2.a.a.s > 0 && spanStart3 >= i7 && spanStart3 < indexOf) {
                                vo9Var2.f = i5;
                            }
                            i10++;
                            vo9VarArr2 = vo9VarArr3;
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
        int d = cr9.d(n);
        this.s = d;
        if (d == 0 && (n instanceof Spanned)) {
            Spanned spanned2 = (Spanned) n;
            vo9[] vo9VarArr4 = (vo9[]) spanned2.getSpans(0, n.length(), vo9.class);
            if (vo9VarArr4.length > 0) {
                Arrays.sort(vo9VarArr4, new ec2(spanned2, (byte) 2));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(n);
                int length3 = vo9VarArr4.length;
                int i11 = 0;
                while (true) {
                    if (i11 < length3) {
                        vo9 vo9Var3 = vo9VarArr4[i11];
                        int spanStart4 = spanned2.getSpanStart(vo9Var3);
                        int spanEnd = spanned2.getSpanEnd(vo9Var3);
                        if (spanStart4 < 0 || spanEnd <= spanStart4) {
                            break;
                        }
                        vp9 vp9Var = vo9Var3.a.a;
                        if (vp9Var.s == 0) {
                            break;
                        }
                        spannableStringBuilder2.replace(spanStart4, spanEnd, vp9Var.b.getText());
                        i11++;
                    } else {
                        this.s = cr9.d(spannableStringBuilder2);
                        break;
                    }
                }
            }
        }
        if (this.s > 0 && (n instanceof Spanned)) {
            for (tp9 tp9Var2 : (tp9[]) ((Spanned) n).getSpans(0, n.length(), tp9.class)) {
                if ((tp9Var2.b & 15) == 14) {
                    tp9Var2.d = true;
                }
            }
        }
        if (n instanceof Spanned) {
            tp9[] tp9VarArr4 = (tp9[]) ((Spanned) n).getSpans(0, n.length(), tp9.class);
            int length4 = tp9VarArr4.length;
            for (int i12 = 0; i12 < length4 && (tp9VarArr4[i12].b & 15) == 0; i12++) {
            }
        }
        this.b = z77.f5(f, 0.0f, i, alignment, wp9Var.w, n, false);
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
        j96 j96Var = null;
        iua.c(null, this.b, this.y, this.x);
        if (this.b.getText() instanceof Spanned) {
            Spanned spanned3 = (Spanned) this.b.getText();
            for (tp9 tp9Var3 : (tp9[]) spanned3.getSpans(0, spanned3.length(), tp9.class)) {
                int i14 = tp9Var3.b;
                if (TLObject.hasFlag(i14, 8192)) {
                    int spanStart5 = spanned3.getSpanStart(tp9Var3);
                    int spanEnd2 = spanned3.getSpanEnd(tp9Var3);
                    if (spanStart5 >= 0 && spanEnd2 > spanStart5) {
                        if (j96Var == null) {
                            j96Var = new j96(true);
                            i2 = 0;
                            j96Var.n = false;
                        } else {
                            i2 = 0;
                        }
                        j96Var.d(this.b, spanStart5, 0.0f);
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
                        j96Var.o = i4;
                        this.b.getSelectionPath(spanStart5, spanEnd2, j96Var);
                    }
                }
            }
            if (j96Var != null) {
                j96Var.n = true;
                this.G = j96Var;
            }
        }
    }

    public static bd0 s(Spanned spanned, int i, int i2, TextPaint textPaint) {
        int[] iArr;
        vo9[] vo9VarArr;
        vo9 vo9Var;
        int i3;
        int i4;
        ?? obj = new Object();
        int i5 = i2 - i;
        if (i5 > 0) {
            gm[] gmVarArr = (gm[]) spanned.getSpans(i, i2, gm.class);
            vw3[] vw3VarArr = (vw3[]) spanned.getSpans(i, i2, vw3.class);
            if (gmVarArr.length == 0 && vw3VarArr.length == 0) {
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
            for (vw3 vw3Var : vw3VarArr) {
                int spanStart2 = spanned.getSpanStart(vw3Var);
                int min2 = Math.min(i2, spanned.getSpanEnd(vw3Var));
                if (spanStart2 >= i && spanStart2 < i2 && min2 > spanStart2) {
                    int i9 = spanStart2 - i;
                    iArr[i9] = Math.max(iArr[i9], min2);
                    obj.c = Math.max(obj.c, vw3Var.getSize(textPaint, spanned, spanStart2, min2, null));
                }
            }
            vo9[] vo9VarArr2 = (vo9[]) spanned.getSpans(i, i2, vo9.class);
            if (vo9VarArr2.length > 0) {
                vo9VarArr = null;
                for (vo9 vo9Var2 : vo9VarArr2) {
                    int spanStart3 = spanned.getSpanStart(vo9Var2);
                    if (vo9Var2.a.a.s > 0 && spanStart3 >= i && spanStart3 < i2) {
                        if (vo9VarArr == null) {
                            vo9VarArr = new vo9[i5];
                        }
                        vo9VarArr[spanStart3 - i] = vo9Var2;
                    }
                }
            } else {
                vo9VarArr = null;
            }
            if (iArr != null || vo9VarArr != null) {
                int i10 = i;
                while (i10 < i2) {
                    int i11 = i10 - i;
                    if (vo9VarArr == null) {
                        vo9Var = null;
                    } else {
                        vo9Var = vo9VarArr[i11];
                    }
                    if (vo9Var != null) {
                        to9 to9Var = vo9Var.a;
                        vp9 vp9Var = to9Var.a;
                        vp9 vp9Var2 = to9Var.a;
                        if (vp9Var.b.getText() instanceof Spanned) {
                            Spanned spanned2 = (Spanned) vp9Var2.b.getText();
                            bd0 s = s(spanned2, 0, spanned2.length(), vp9Var2.b.getPaint());
                            obj.a += s.a;
                            obj.b = Math.max(1, s.b) + obj.b;
                            obj.c = Math.max(obj.c, s.c);
                            i10 = Math.min(i2, spanned.getSpanEnd(vo9Var));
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
        wp9 wp9Var = this.a;
        boolean D = wp9Var.D();
        TextPaint textPaint = wp9Var.w;
        if (D) {
            i = zsb.Wc;
        } else {
            i = zsb.Vc;
        }
        int v0 = zsb.v0(i, wp9Var.D);
        textPaint.setColor(v0);
        if (wp9Var.D()) {
            i2 = zsb.Yc;
        } else {
            i2 = zsb.Xc;
        }
        textPaint.linkColor = zsb.v0(i2, wp9Var.D);
        j96 j96Var = this.G;
        if (j96Var != null) {
            if (U == null) {
                Paint paint = new Paint(1);
                U = paint;
                paint.setPathEffect(j96.c());
            }
            U.setColor((wp9Var.y.h() & 16777215) | 855638016);
            canvas.drawPath(j96Var, U);
        }
        if (view != null) {
            view2 = view;
        } else {
            view2 = this.T;
        }
        q96 q96Var = this.J;
        if (q96Var != null && q96Var.g(canvas) && view2 != null) {
            view2.invalidate();
        }
        StaticLayout staticLayout = this.b;
        AtomicReference atomicReference = this.E;
        ArrayList arrayList = this.x;
        iua.h(view2, false, v0, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        StaticLayout staticLayout2 = this.b;
        sua.a(canvas, staticLayout2);
        if (!wp9Var.E()) {
            gm.drawAnimatedEmojis(canvas, this.b, this.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
        }
        float f = wp9Var.V;
        if (f > 0.0f) {
            z77 z77Var = wp9Var.b;
            if (!wp9Var.O && (z77Var == null || !fg7.s1(wp9Var.a).j4.z(z77Var))) {
                z = false;
            } else {
                z = true;
            }
            if (this.I == null) {
                ae6 ae6Var = new ae6();
                this.I = ae6Var;
                ae6Var.D = true;
                j96 j96Var2 = new j96(true);
                this.H = j96Var2;
                j96Var2.c = true;
                this.I.l(j96Var2);
                this.I.j(5.0f);
                this.I.b = -1L;
                this.H.reset();
                this.H.d(staticLayout2, 0, 0.0f);
                this.H.n = false;
                staticLayout2.getSelectionPath(0, staticLayout2.getText().length(), this.H);
                j96 j96Var3 = this.H;
                j96Var3.n = true;
                j96Var3.a();
                this.I.k();
            }
            ae6 ae6Var2 = this.I;
            if (z) {
                if (ae6Var2.d() || this.I.c()) {
                    ae6 ae6Var3 = this.I;
                    ae6Var3.b = -1L;
                    ae6Var3.c = -1L;
                }
            } else if (!ae6Var2.d() && !this.I.c()) {
                this.I.a();
            }
            if (wp9Var.D()) {
                i3 = zsb.Yc;
            } else {
                i3 = zsb.Xc;
            }
            int v02 = zsb.v0(i3, wp9Var.D);
            this.I.g(zsb.p1(0.05f, v02), zsb.p1(0.15f, v02), zsb.p1(0.1f, v02), zsb.p1(0.3f, v02));
            this.I.setAlpha((int) (f * 255.0f));
            this.I.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean e(vo9 vo9Var, float f, float f2) {
        float M = gl.M(8.0f);
        RectF rectF = vo9Var.c;
        if (f < rectF.left - M || f >= rectF.right + M || f2 < rectF.top - M || f2 >= rectF.bottom + M) {
            StaticLayout staticLayout = this.b;
            vo9 vo9Var2 = null;
            if (staticLayout.getText() instanceof Spanned) {
                Spanned spanned = (Spanned) staticLayout.getText();
                vo9[] vo9VarArr = (vo9[]) spanned.getSpans(0, spanned.length(), vo9.class);
                if (vo9VarArr.length == 1) {
                    int spanStart = spanned.getSpanStart(vo9VarArr[0]);
                    int spanEnd = spanned.getSpanEnd(vo9VarArr[0]);
                    int i = 0;
                    while (true) {
                        if (i < spanned.length()) {
                            if ((i < spanStart || i >= spanEnd) && !Character.isWhitespace(spanned.charAt(i))) {
                                break;
                            }
                            i++;
                        } else {
                            vo9Var2 = vo9VarArr[0];
                            break;
                        }
                    }
                }
            }
            if (vo9Var != vo9Var2 || !this.S.contains(f, f2)) {
                return false;
            }
        }
        return true;
    }

    public final void f() {
        r89 r89Var = this.K;
        if (r89Var != null) {
            gl.r(r89Var);
            this.K = null;
        }
    }

    public final void g(android.text.style.CharacterStyle r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vp9.g(android.text.style.CharacterStyle, boolean):void");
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
            gm.release((View) null, this.F);
            this.F = null;
            q96 q96Var = this.J;
            if (q96Var != null) {
                q96Var.c = null;
            }
            vo9[] p = p();
            if (p != null) {
                for (vo9 vo9Var : p) {
                    View view3 = this.T;
                    vo9Var.h = null;
                    vo9Var.a.a.h(view3);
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
            this.F = gm.update(0, view, z, this.F, this.b);
            q96 q96Var = this.J;
            if (q96Var != null) {
                q96Var.c = this.T;
            }
            vo9[] p = p();
            if (p != null) {
                for (vo9 vo9Var : p) {
                    View view3 = this.T;
                    vo9Var.h = view3;
                    vo9Var.a.a(view3);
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
        wp9 wp9Var = this.a;
        boolean D = wp9Var.D();
        TextPaint textPaint = wp9Var.w;
        if (D) {
            i2 = zsb.Wc;
        } else {
            i2 = zsb.Vc;
        }
        int v0 = zsb.v0(i2, wp9Var.D);
        textPaint.setColor(v0);
        if (wp9Var.D()) {
            i3 = zsb.Yc;
        } else {
            i3 = zsb.Xc;
        }
        textPaint.linkColor = zsb.v0(i3, wp9Var.D);
        fm7.b(canvas, this.b, i, f, new af(this, this.T, v0, (byte) 14));
        canvas.restore();
    }

    public final int n() {
        if (this.r) {
            return 0;
        }
        return this.f;
    }

    public final boolean o(CharacterStyle characterStyle, ko9 ko9Var) {
        StaticLayout staticLayout = this.b;
        if (staticLayout.getText() instanceof Spanned) {
            Spanned spanned = (Spanned) staticLayout.getText();
            int spanStart = spanned.getSpanStart(characterStyle);
            int spanEnd = spanned.getSpanEnd(characterStyle);
            if (spanStart >= 0 && spanEnd > spanStart) {
                ko9Var.a = staticLayout;
                ko9Var.b = spanStart;
                ko9Var.c = spanEnd;
                ko9Var.d = staticLayout.getWidth();
                return true;
            }
            return false;
        }
        return false;
    }

    public final vo9[] p() {
        StaticLayout staticLayout = this.b;
        if (!(staticLayout.getText() instanceof Spanned)) {
            return null;
        }
        Spanned spanned = (Spanned) staticLayout.getText();
        return (vo9[]) spanned.getSpans(0, spanned.length(), vo9.class);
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
        tp9 tp9Var;
        tp9 tp9Var2;
        int spanEnd;
        tp9 tp9Var3;
        int spanStart;
        int actionMasked = motionEvent.getActionMasked();
        int n = n() + ((int) motionEvent.getX());
        int y = (int) motionEvent.getY();
        ArrayList arrayList = this.x;
        wp9 wp9Var = this.a;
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
                iua iuaVar = (iua) obj;
                if (iuaVar.getBounds().contains(n, y)) {
                    this.M = iuaVar;
                    return true;
                }
            }
            vo9[] p = p();
            if (p != null) {
                for (vo9 vo9Var : p) {
                    if (e(vo9Var, n, y)) {
                        to9 to9Var = vo9Var.a;
                        if (to9Var.b) {
                            return true;
                        }
                        this.R = vo9Var;
                        this.L = false;
                        to9Var.n(true);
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
                        u96 u96Var = new u96(this.N, wp9Var.D, f, y, 0);
                        j96 b = u96Var.b();
                        b.d(staticLayout, this.O, 0.0f);
                        staticLayout.getSelectionPath(this.O, this.P, b);
                        q96 q96Var = this.J;
                        if (q96Var == null) {
                            q96Var = new q96(this.T);
                            this.J = q96Var;
                        }
                        q96Var.a(u96Var, null);
                        View view2 = this.T;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        u();
                        return true;
                    }
                    tp9[] tp9VarArr = (tp9[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, tp9.class);
                    if (tp9VarArr != null) {
                        int length = tp9VarArr.length;
                        int i3 = 0;
                        while (i3 < length) {
                            z2 = z3;
                            tp9Var = tp9VarArr[i3];
                            if (TLObject.hasFlag(tp9Var.b, 256)) {
                                break;
                            }
                            i3++;
                            z3 = z2;
                        }
                    }
                    z2 = z3;
                    tp9Var = null;
                    if (tp9Var != null) {
                        int spanStart2 = spannable.getSpanStart(tp9Var);
                        int spanEnd2 = spannable.getSpanEnd(tp9Var);
                        while (spanStart2 > 0) {
                            int i4 = spanStart2 - 1;
                            tp9[] tp9VarArr2 = (tp9[]) spannable.getSpans(i4, i4, tp9.class);
                            int length2 = tp9VarArr2.length;
                            int i5 = i;
                            while (true) {
                                if (i5 < length2) {
                                    tp9Var3 = tp9VarArr2[i5];
                                    if (TLObject.hasFlag(tp9Var3.b, 256)) {
                                        break;
                                    }
                                    i5++;
                                } else {
                                    tp9Var3 = null;
                                    break;
                                }
                            }
                            if (tp9Var3 == null || (spanStart = spannable.getSpanStart(tp9Var3)) >= spanStart2) {
                                break;
                            }
                            spanStart2 = spanStart;
                            i = 0;
                        }
                        while (spanEnd2 < spannable.length()) {
                            tp9[] tp9VarArr3 = (tp9[]) spannable.getSpans(spanEnd2, spanEnd2, tp9.class);
                            int length3 = tp9VarArr3.length;
                            int i6 = 0;
                            while (true) {
                                if (i6 < length3) {
                                    tp9Var2 = tp9VarArr3[i6];
                                    if (TLObject.hasFlag(tp9Var2.b, 256)) {
                                        break;
                                    }
                                    i6++;
                                } else {
                                    tp9Var2 = null;
                                    break;
                                }
                            }
                            if (tp9Var2 == null || (spanEnd = spannable.getSpanEnd(tp9Var2)) <= spanEnd2) {
                                break;
                            }
                            spanEnd2 = spanEnd;
                        }
                        this.N = tp9Var;
                        this.O = spanStart2;
                        this.P = spanEnd2;
                        this.L = false;
                        u96 u96Var2 = new u96(tp9Var, wp9Var.D, f, y, 0);
                        j96 b2 = u96Var2.b();
                        b2.d(staticLayout, spanStart2, 0.0f);
                        staticLayout.getSelectionPath(spanStart2, spanEnd2, b2);
                        q96 q96Var2 = this.J;
                        if (q96Var2 == null) {
                            q96Var2 = new q96(this.T);
                            this.J = q96Var2;
                        }
                        q96Var2.a(u96Var2, null);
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
            vo9 vo9Var2 = this.R;
            if (vo9Var2 != null) {
                if (e(vo9Var2, n, y)) {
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
                vo9 vo9Var3 = this.R;
                this.R = null;
                vo9Var3.a.n(false);
                if (!this.L) {
                    View view4 = this.T;
                    if (view4 != null) {
                        view4.playSoundEffect(0);
                    }
                    yc2 yc2Var = wp9Var.E;
                    sc2 sc2Var = wp9Var.F;
                    if (yc2Var != null && sc2Var != null) {
                        sc2Var.L0(yc2Var, vo9Var3.b);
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
                this.M.q = new up9(this, view5, wp9Var);
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj2 = arrayList.get(i7);
                    i7++;
                    ((iua) obj2).k(n, y, sqrt, false);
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
                q96 q96Var3 = this.J;
                if (q96Var3 != null) {
                    q96Var3.e(true);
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
                yc2 yc2Var2 = wp9Var.E;
                sc2 sc2Var2 = wp9Var.F;
                if (yc2Var2 != null && sc2Var2 != null) {
                    View view6 = this.T;
                    if (view6 != null) {
                        view6.playSoundEffect(0);
                    }
                    sc2Var2.D1(gmVar);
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
                q96 q96Var4 = this.J;
                if (q96Var4 != null) {
                    q96Var4.e(true);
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
        r89 r89Var = new r89(this, (byte) 18);
        this.K = r89Var;
        gl.e3(r89Var, ViewConfiguration.getLongPressTimeout());
    }

    public vp9(wp9 wp9Var, SpannableStringBuilder spannableStringBuilder, int i, Layout.Alignment alignment) {
        this(wp9Var, spannableStringBuilder, i, alignment, 1.0f);
    }

    public vp9(wp9 wp9Var, SpannableStringBuilder spannableStringBuilder, int i) {
        this(wp9Var, spannableStringBuilder, i, Layout.Alignment.ALIGN_NORMAL);
    }
}
