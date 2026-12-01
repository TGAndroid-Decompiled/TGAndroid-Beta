package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public abstract class t1 extends FrameLayout implements xsb {
    public static final int d0 = gl.M(76.0f);
    public static final int e0 = -2146483649;
    public StaticLayout E;
    public final q96 F;
    public q1 G;
    public ae6 H;
    public final e I;
    public final atb J;
    public final FrameLayout K;
    public final rf0 L;
    public StaticLayout M;
    public StaticLayout[] N;
    public int O;
    public Point[] P;
    public boolean Q;
    public boolean R;
    public int S;
    public final Paint T;
    public final float U;
    public final p1 V;
    public float W;
    public StaticLayout a;
    public ValueAnimator a0;
    public String b;
    public int b0;
    public int c;
    public boolean c0;
    public int d;
    public SpannableStringBuilder e;
    public SpannableStringBuilder f;
    public final TextView h;
    public final m1 n;
    public final FrameLayout r;
    public final FrameLayout s;
    public final Drawable w;
    public u96 x;
    public float y;

    public t1(Context context, e eVar, atb atbVar) {
        super(context);
        int i;
        new j96(true);
        this.N = null;
        this.O = -1;
        this.Q = false;
        Paint paint = new Paint();
        this.T = paint;
        this.U = gl.M(3.0f);
        this.V = new p1(this, (byte) 0);
        this.W = 0.0f;
        this.b0 = 0;
        this.c0 = false;
        this.J = atbVar;
        this.I = eVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.K = frameLayout;
        frameLayout.setImportantForAccessibility(2);
        this.F = new q96(frameLayout);
        this.L = etb.Y(etb.v0(etb.i6, atbVar), 0, 0);
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setVisibility(8);
        cub.X(textView, etb.z6, atbVar);
        zo8.w(textView, 1, 13.0f, 1, 1);
        textView.setSingleLine(true);
        if (ue6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i);
        textView.setImportantForAccessibility(2);
        textView.setFocusable(false);
        frameLayout.addView(textView, vxe.d(-2, -2.0f, (ue6.a0 ? 5 : 3) | 80, 18.0f, 0.0f, 18.0f, 10.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        Drawable e = m00.e(context, 2131231231);
        int i2 = etb.d6;
        cub.x(this, e, i2, atbVar, PorterDuff.Mode.SRC_ATOP);
        frameLayout2.setBackground(e);
        addView(frameLayout2, vxe.d(-1, 12.0f, 87, 16.0f, 0.0f, 16.0f, 0.0f));
        addView(frameLayout, vxe.e(-1, -1, 55));
        ?? textView2 = new TextView(context);
        textView2.a = false;
        this.n = textView2;
        cub.X(textView2, etb.n6, atbVar);
        textView2.setTextSize(1, 16.0f);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setText(ue6.M0(2131751418, null));
        textView2.setOnClickListener(new k1(this, (byte) 0));
        textView2.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.r = frameLayout3;
        Drawable e2 = m00.e(context, 2131231232);
        this.w = e2;
        cub.x(this, e2, i2, atbVar, PorterDuff.Mode.MULTIPLY);
        frameLayout3.setBackground(e2);
        frameLayout3.setPadding(gl.M(4.0f) + frameLayout3.getPaddingLeft(), gl.M(1.0f), 0, gl.M(3.0f));
        frameLayout3.addView((View) textView2, vxe.c(-2.0f, -2));
        addView(frameLayout3, vxe.d(-2, -2.0f, 85, 18.0f - (frameLayout3.getPaddingLeft() / gl.p), 0.0f, 18.0f - (frameLayout3.getPaddingRight() / gl.p), 6.0f));
        paint.setColor(etb.v0(i2, atbVar));
        setWillNotDraw(false);
    }

    public static StaticLayout c(int i, CharSequence charSequence) {
        Layout.Alignment alignment;
        if (Build.VERSION.SDK_INT >= 24) {
            StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), etb.P1, Math.max(1, i)).setBreakStrategy(0).setHyphenationFrequency(0);
            if (ue6.a0) {
                alignment = n5b.a();
            } else {
                Layout.Alignment[] alignmentArr = n5b.a;
                if (alignmentArr.length >= 5) {
                    alignment = alignmentArr[3];
                } else {
                    alignment = Layout.Alignment.ALIGN_NORMAL;
                }
            }
            return hyphenationFrequency.setAlignment(alignment).build();
        }
        return new StaticLayout(charSequence, etb.P1, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
    }

    private void setHeight(int i) {
        lc9 lc9Var = (lc9) getLayoutParams();
        boolean z = true;
        if (lc9Var == null) {
            if (getMinimumHeight() == 0) {
                getHeight();
            } else {
                getMinimumHeight();
            }
            lc9Var = new lc9(-1, i);
        } else {
            if (((ViewGroup.MarginLayoutParams) lc9Var).height == i) {
                z = false;
            }
            ((ViewGroup.MarginLayoutParams) lc9Var).height = i;
        }
        if (z) {
            setLayoutParams(lc9Var);
        }
    }

    private void setShowMoreMarginBottom(int i) {
        FrameLayout frameLayout = this.r;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
        if (layoutParams.bottomMargin != i) {
            layoutParams.bottomMargin = i;
            frameLayout.setLayoutParams(layoutParams);
        }
    }

    public final void a(int i, boolean z) {
        boolean z2;
        int i2;
        int height;
        boolean z3;
        float f;
        int i3 = 0;
        if (this.R) {
            this.c0 = false;
        }
        SpannableStringBuilder spannableStringBuilder = this.e;
        FrameLayout frameLayout = this.K;
        m1 m1Var = this.n;
        if (spannableStringBuilder != null && (i != this.b0 || z)) {
            StaticLayout c = c(i, spannableStringBuilder);
            this.a = c;
            if (c.getLineCount() >= 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.c0 = z2;
            int lineCount = this.a.getLineCount();
            FrameLayout frameLayout2 = this.r;
            if (lineCount >= 3 && this.c0) {
                int max = Math.max(this.a.getLineStart(2), this.a.getLineEnd(2));
                if (this.e.charAt(max - 1) == '\n') {
                    max--;
                }
                int i4 = max - 1;
                if (this.e.charAt(i4) != ' ' && this.e.charAt(i4) != '\n') {
                    z3 = true;
                } else {
                    z3 = false;
                }
                this.Q = z3;
                this.M = c(i, this.e.subSequence(0, max));
                this.N = new StaticLayout[this.a.getLineCount() - 3];
                this.P = new Point[this.a.getLineCount() - 3];
                float lineRight = this.M.getLineRight(this.M.getLineCount() - 1);
                boolean z4 = this.Q;
                float f2 = this.U;
                if (z4) {
                    f = f2;
                } else {
                    f = 0.0f;
                }
                float f3 = lineRight + f;
                this.O = -1;
                if (frameLayout2.getMeasuredWidth() <= 0) {
                    int i5 = e0;
                    frameLayout2.measure(i5, i5);
                }
                for (int i6 = 3; i6 < this.a.getLineCount(); i6++) {
                    int lineStart = this.a.getLineStart(i6);
                    int lineEnd = this.a.getLineEnd(i6);
                    StaticLayout c2 = c(i, this.e.subSequence(Math.min(lineStart, lineEnd), Math.max(lineStart, lineEnd)));
                    int i7 = i6 - 3;
                    this.N[i7] = c2;
                    this.P[i7] = new Point();
                    if (this.O == -1) {
                        if (f3 > frameLayout2.getPaddingLeft() + (i - frameLayout2.getMeasuredWidth())) {
                            this.O = i7;
                        }
                    }
                    f3 += c2.getLineRight(0) + f2;
                }
                if (f3 < frameLayout2.getPaddingLeft() + (i - frameLayout2.getMeasuredWidth())) {
                    this.c0 = false;
                }
            }
            if (!this.c0) {
                this.M = null;
                this.N = null;
            }
            this.b0 = i;
            frameLayout.setMinimumHeight(g());
            if (this.c0 && this.M != null) {
                if (this.h.getVisibility() == 0) {
                    i2 = gl.M(20.0f);
                } else {
                    i2 = 0;
                }
                int min = Math.min(d0 + i2, g()) - gl.M(8.0f);
                StaticLayout staticLayout = this.M;
                int lineBottom = ((min - staticLayout.getLineBottom(staticLayout.getLineCount() - 1)) - frameLayout2.getPaddingBottom()) - m1Var.getPaddingBottom();
                if (m1Var.getLayout() == null) {
                    height = 0;
                } else {
                    height = m1Var.getLayout().getHeight() - m1Var.getLayout().getLineBottom(m1Var.getLineCount() - 1);
                }
                setShowMoreMarginBottom(lineBottom - height);
            }
        }
        if (!this.c0) {
            i3 = 8;
        }
        m1Var.setVisibility(i3);
        if (!this.c0 && frameLayout.getBackground() == null) {
            frameLayout.setBackground(this.L);
        }
        if (this.c0 && this.W < 1.0f && frameLayout.getBackground() != null) {
            frameLayout.setBackground(null);
        }
    }

    public final u96 b(StaticLayout staticLayout, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        int i6 = i4 - i2;
        try {
            int lineForVertical = staticLayout.getLineForVertical(i6);
            float f = i5;
            int offsetForHorizontal = staticLayout.getOffsetForHorizontal(lineForVertical, f);
            float lineLeft = staticLayout.getLineLeft(lineForVertical);
            if (lineLeft <= f && lineLeft + staticLayout.getLineWidth(lineForVertical) >= f && i6 >= 0 && i6 <= staticLayout.getHeight()) {
                Spannable spannable = (Spannable) staticLayout.getText();
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                if (clickableSpanArr.length != 0 && !gl.B1()) {
                    u96 u96Var = new u96(clickableSpanArr[0], this.J, i3, i4, 0);
                    int v0 = etb.v0(etb.Ce, this.J);
                    RectF rectF = ProfileActivity.Z6;
                    u96Var.d(v0);
                    int spanStart = spannable.getSpanStart(clickableSpanArr[0]);
                    int spanEnd = spannable.getSpanEnd(clickableSpanArr[0]);
                    j96 b = u96Var.b();
                    float f2 = i2;
                    this.y = f2;
                    b.d(staticLayout, spanStart, f2);
                    staticLayout.getSelectionPath(spanStart, spanEnd, b);
                    return u96Var;
                }
                return null;
            }
            return null;
        } catch (Exception e) {
            zd4.g(e, true);
            return null;
        }
    }

    public final void d(ClickableSpan clickableSpan, Layout layout, float f) {
        q1 q1Var = this.G;
        q1 q1Var2 = null;
        if (q1Var != null) {
            q1Var.a(false);
            this.G = null;
        }
        if (layout != null && clickableSpan != null) {
            q1Var2 = new q1(this, layout, clickableSpan, f);
        }
        this.G = q1Var2;
        if (clickableSpan instanceof ldc) {
            String url = ((ldc) clickableSpan).getURL();
            if (!url.startsWith("@") && !url.startsWith("#") && !url.startsWith("$") && !url.startsWith("/")) {
                return;
            }
            q1 q1Var3 = this.G;
            ProfileActivity profileActivity = ((jw8) this).f0.e;
            RectF rectF = ProfileActivity.Z6;
            profileActivity.f3(url, q1Var3);
        } else if (clickableSpan instanceof URLSpan) {
            String url2 = ((URLSpan) clickableSpan).getURL();
            if (gl.E3(url2)) {
                ij.o0(this.I, url2, true, true, true, false, this.G, null, null);
                return;
            }
            y01.s(getContext(), Uri.parse(url2), true, true, this.G);
        } else {
            clickableSpan.onClick(this);
        }
    }

    @Override
    public final void draw(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t1.draw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return false;
    }

    public final void e() {
        this.F.e(true);
        this.x = null;
        gl.r(this.V);
        invalidate();
    }

    public final void f(String str, String str2, boolean z) {
        String str3;
        if (!TextUtils.isEmpty(str) && !TextUtils.equals(str, this.b)) {
            try {
                str3 = gl.U.matcher(str).replaceAll("\u200c");
            } catch (Throwable unused) {
                str3 = str;
            }
            try {
                this.b = str3;
            } catch (Throwable unused2) {
                this.b = str;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.b);
            this.e = spannableStringBuilder;
            this.f = null;
            z77.e(false, spannableStringBuilder, false, false, !z);
            yw3.l(this.e, etb.P1.getFontMetricsInt(), false);
            int i = this.b0;
            if (i <= 0) {
                i = gl.q.x - gl.M(36.0f);
                this.b0 = i;
            }
            a(i, true);
            i();
            TextView textView = this.h;
            int visibility = textView.getVisibility();
            if (TextUtils.isEmpty(str2)) {
                textView.setVisibility(8);
            } else {
                textView.setText(str2);
                textView.setVisibility(0);
            }
            if (visibility != textView.getVisibility()) {
                a(this.b0, true);
            }
            requestLayout();
        }
    }

    public final int g() {
        int M;
        StaticLayout staticLayout = this.a;
        if (staticLayout != null) {
            M = staticLayout.getHeight();
        } else {
            M = gl.M(20.0f);
        }
        int M2 = gl.M(16.0f) + M;
        if (this.h.getVisibility() == 0) {
            return gl.M(23.0f) + M2;
        }
        return M2;
    }

    public final void h() {
        ValueAnimator valueAnimator = this.a0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.a0 = null;
        }
        float f = this.W;
        g();
        Typeface typeface = gl.a;
        this.a0 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ?? obj = new Object();
        obj.a = 0.0f;
        obj.b = 0.0f;
        this.a0.addUpdateListener(new l1(this, new AtomicReference(Float.valueOf(f)), f, 1.0f, (s1) obj));
        this.a0.addListener(new h0(this, (byte) 1));
        this.a0.setDuration(Math.abs(f - 1.0f) * 1250.0f * 2.0f);
        this.a0.start();
    }

    public final int i() {
        int i;
        int g = g();
        if (this.h.getVisibility() == 0) {
            i = gl.M(20.0f);
        } else {
            i = 0;
        }
        float min = Math.min(d0 + i, g());
        if (this.c0) {
            g = (int) gl.S1(min, g, this.W);
        }
        setHeight(g);
        return g;
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.a != null) {
            SpannableStringBuilder spannableStringBuilder = this.f;
            if (spannableStringBuilder == null) {
                SpannableStringBuilder spannableStringBuilder2 = this.e;
                if (spannableStringBuilder2 == null) {
                    spannableStringBuilder = null;
                } else {
                    ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), ClickableSpan.class);
                    if (clickableSpanArr != null && clickableSpanArr.length != 0) {
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(this.e);
                        for (ClickableSpan clickableSpan : clickableSpanArr) {
                            int spanStart = spannableStringBuilder3.getSpanStart(clickableSpan);
                            int spanEnd = spannableStringBuilder3.getSpanEnd(clickableSpan);
                            if (spanStart >= 0 && spanEnd > spanStart) {
                                spannableStringBuilder3.removeSpan(clickableSpan);
                                spannableStringBuilder3.setSpan(new r1(this, clickableSpan, (byte) 0), spanStart, spanEnd, 33);
                            }
                        }
                        this.f = spannableStringBuilder3;
                        spannableStringBuilder = spannableStringBuilder3;
                    } else {
                        spannableStringBuilder = this.e;
                        this.f = spannableStringBuilder;
                    }
                }
            }
            CharSequence text = this.h.getText();
            accessibilityNodeInfo.setClassName("android.widget.TextView");
            if (TextUtils.isEmpty(text)) {
                accessibilityNodeInfo.setText(spannableStringBuilder);
            } else {
                accessibilityNodeInfo.setText(TextUtils.concat(text, ": ", spannableStringBuilder));
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        a(View.MeasureSpec.getSize(i) - gl.M(36.0f), false);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i(), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t1.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setMoreButtonDisabled(boolean z) {
        this.R = z;
    }

    @Override
    public final void updateColors() {
        TextPaint textPaint = etb.P1;
        int i = etb.Xc;
        atb atbVar = this.J;
        int v0 = etb.v0(i, atbVar);
        RectF rectF = ProfileActivity.Z6;
        textPaint.linkColor = v0;
        try {
            int v02 = etb.v0(etb.i6, atbVar);
            rf0 rf0Var = this.L;
            if (rf0Var != null && v02 != this.S) {
                this.S = v02;
                etb.F1(rf0Var, v02, true);
            }
            this.T.setColor(etb.v0(etb.d6, atbVar));
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
