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
public abstract class s1 extends FrameLayout implements tue {
    public static final int g0 = pm.M(76.0f);
    public static final int h0 = -2146483649;
    public StaticLayout H;
    public final x96 I;
    public p1 J;
    public ge6 K;
    public final e L;
    public final wue M;
    public final FrameLayout N;
    public final rq9 O;
    public StaticLayout P;
    public StaticLayout[] Q;
    public int R;
    public Point[] S;
    public boolean T;
    public boolean U;
    public int V;
    public final Paint W;
    public StaticLayout a;
    public final float a0;
    public String b;
    public final o1 b0;
    public int c;
    public float c0;
    public int d;
    public ValueAnimator d0;
    public SpannableStringBuilder e;
    public int e0;
    public SpannableStringBuilder f;
    public boolean f0;
    public final TextView h;
    public final l1 n;
    public final FrameLayout r;
    public final FrameLayout s;
    public final Drawable w;
    public ba6 x;
    public float y;

    public s1(Context context, e eVar, wue wueVar) {
        super(context);
        int i;
        new q96(true);
        this.Q = null;
        this.R = -1;
        this.T = false;
        Paint paint = new Paint();
        this.W = paint;
        this.a0 = pm.M(3.0f);
        this.b0 = new o1(this, (byte) 0);
        this.c0 = 0.0f;
        this.e0 = 0;
        this.f0 = false;
        this.M = wueVar;
        this.L = eVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.N = frameLayout;
        frameLayout.setImportantForAccessibility(2);
        this.I = new x96(frameLayout);
        this.O = ave.W(ave.u0(ave.c6, wueVar), 0, 0);
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setVisibility(8);
        bwe.X(textView, ave.t6, wueVar);
        qp8.x(textView, 1, 13.0f, 1, 1);
        textView.setSingleLine(true);
        if (rf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i);
        textView.setImportantForAccessibility(2);
        textView.setFocusable(false);
        frameLayout.addView(textView, g2i.d(-2, -2.0f, (rf6.a0 ? 5 : 3) | 80, 18.0f, 0.0f, 18.0f, 10.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        Drawable e = c50.e(context, 2131231234);
        int i2 = ave.X5;
        bwe.x(this, e, i2, wueVar, PorterDuff.Mode.SRC_ATOP);
        frameLayout2.setBackground(e);
        addView(frameLayout2, g2i.d(-1, 12.0f, 87, 16.0f, 0.0f, 16.0f, 0.0f));
        addView(frameLayout, g2i.e(-1, -1, 55));
        ?? textView2 = new TextView(context);
        textView2.a = false;
        this.n = textView2;
        bwe.X(textView2, ave.h6, wueVar);
        textView2.setTextSize(1, 16.0f);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setText(rf6.M0(2131751384, null));
        textView2.setOnClickListener(new j1(this, (byte) 0));
        textView2.setPadding(pm.M(2.0f), 0, pm.M(2.0f), 0);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.r = frameLayout3;
        Drawable e2 = c50.e(context, 2131231235);
        this.w = e2;
        bwe.x(this, e2, i2, wueVar, PorterDuff.Mode.MULTIPLY);
        frameLayout3.setBackground(e2);
        frameLayout3.setPadding(pm.M(4.0f) + frameLayout3.getPaddingLeft(), pm.M(1.0f), 0, pm.M(3.0f));
        frameLayout3.addView((View) textView2, g2i.c(-2.0f, -2));
        addView(frameLayout3, g2i.d(-2, -2.0f, 85, 18.0f - (frameLayout3.getPaddingLeft() / pm.p), 0.0f, 18.0f - (frameLayout3.getPaddingRight() / pm.p), 6.0f));
        paint.setColor(ave.u0(i2, wueVar));
        setWillNotDraw(false);
    }

    public static StaticLayout c(int i, CharSequence charSequence) {
        Layout.Alignment alignment;
        if (Build.VERSION.SDK_INT >= 24) {
            StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), ave.N1, Math.max(1, i)).setBreakStrategy(0).setHyphenationFrequency(0);
            if (rf6.a0) {
                alignment = o3b.a();
            } else {
                Layout.Alignment[] alignmentArr = o3b.a;
                if (alignmentArr.length >= 5) {
                    alignment = alignmentArr[3];
                } else {
                    alignment = Layout.Alignment.ALIGN_NORMAL;
                }
            }
            return hyphenationFrequency.setAlignment(alignment).build();
        }
        return new StaticLayout(charSequence, ave.N1, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
    }

    private void setHeight(int i) {
        dc9 dc9Var = (dc9) getLayoutParams();
        boolean z = true;
        if (dc9Var == null) {
            if (getMinimumHeight() == 0) {
                getHeight();
            } else {
                getMinimumHeight();
            }
            dc9Var = new dc9(-1, i);
        } else {
            if (((ViewGroup.MarginLayoutParams) dc9Var).height == i) {
                z = false;
            }
            ((ViewGroup.MarginLayoutParams) dc9Var).height = i;
        }
        if (z) {
            setLayoutParams(dc9Var);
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
        if (this.U) {
            this.f0 = false;
        }
        SpannableStringBuilder spannableStringBuilder = this.e;
        FrameLayout frameLayout = this.N;
        l1 l1Var = this.n;
        if (spannableStringBuilder != null && (i != this.e0 || z)) {
            StaticLayout c = c(i, spannableStringBuilder);
            this.a = c;
            if (c.getLineCount() >= 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.f0 = z2;
            int lineCount = this.a.getLineCount();
            FrameLayout frameLayout2 = this.r;
            if (lineCount >= 3 && this.f0) {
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
                this.T = z3;
                this.P = c(i, this.e.subSequence(0, max));
                this.Q = new StaticLayout[this.a.getLineCount() - 3];
                this.S = new Point[this.a.getLineCount() - 3];
                float lineRight = this.P.getLineRight(this.P.getLineCount() - 1);
                boolean z4 = this.T;
                float f2 = this.a0;
                if (z4) {
                    f = f2;
                } else {
                    f = 0.0f;
                }
                float f3 = lineRight + f;
                this.R = -1;
                if (frameLayout2.getMeasuredWidth() <= 0) {
                    int i5 = h0;
                    frameLayout2.measure(i5, i5);
                }
                for (int i6 = 3; i6 < this.a.getLineCount(); i6++) {
                    int lineStart = this.a.getLineStart(i6);
                    int lineEnd = this.a.getLineEnd(i6);
                    StaticLayout c2 = c(i, this.e.subSequence(Math.min(lineStart, lineEnd), Math.max(lineStart, lineEnd)));
                    int i7 = i6 - 3;
                    this.Q[i7] = c2;
                    this.S[i7] = new Point();
                    if (this.R == -1) {
                        if (f3 > frameLayout2.getPaddingLeft() + (i - frameLayout2.getMeasuredWidth())) {
                            this.R = i7;
                        }
                    }
                    f3 += c2.getLineRight(0) + f2;
                }
                if (f3 < frameLayout2.getPaddingLeft() + (i - frameLayout2.getMeasuredWidth())) {
                    this.f0 = false;
                }
            }
            if (!this.f0) {
                this.P = null;
                this.Q = null;
            }
            this.e0 = i;
            frameLayout.setMinimumHeight(g());
            if (this.f0 && this.P != null) {
                if (this.h.getVisibility() == 0) {
                    i2 = pm.M(20.0f);
                } else {
                    i2 = 0;
                }
                int min = Math.min(g0 + i2, g()) - pm.M(8.0f);
                StaticLayout staticLayout = this.P;
                int lineBottom = ((min - staticLayout.getLineBottom(staticLayout.getLineCount() - 1)) - frameLayout2.getPaddingBottom()) - l1Var.getPaddingBottom();
                if (l1Var.getLayout() == null) {
                    height = 0;
                } else {
                    height = l1Var.getLayout().getHeight() - l1Var.getLayout().getLineBottom(l1Var.getLineCount() - 1);
                }
                setShowMoreMarginBottom(lineBottom - height);
            }
        }
        if (!this.f0) {
            i3 = 8;
        }
        l1Var.setVisibility(i3);
        if (!this.f0 && frameLayout.getBackground() == null) {
            frameLayout.setBackground(this.O);
        }
        if (this.f0 && this.c0 < 1.0f && frameLayout.getBackground() != null) {
            frameLayout.setBackground(null);
        }
    }

    public final ba6 b(StaticLayout staticLayout, int i, int i2, int i3, int i4) {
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
                if (clickableSpanArr.length != 0 && !pm.E1()) {
                    ba6 ba6Var = new ba6(clickableSpanArr[0], this.M, i3, i4, 0);
                    int u0 = ave.u0(ave.we, this.M);
                    RectF rectF = ProfileActivity.o7;
                    ba6Var.d(u0);
                    int spanStart = spannable.getSpanStart(clickableSpanArr[0]);
                    int spanEnd = spannable.getSpanEnd(clickableSpanArr[0]);
                    q96 b = ba6Var.b();
                    float f2 = i2;
                    this.y = f2;
                    b.d(staticLayout, spanStart, f2);
                    staticLayout.getSelectionPath(spanStart, spanEnd, b);
                    return ba6Var;
                }
                return null;
            }
            return null;
        } catch (Exception e) {
            qe4.g(e, true);
            return null;
        }
    }

    public final void d(ClickableSpan clickableSpan, Layout layout, float f) {
        p1 p1Var = this.J;
        p1 p1Var2 = null;
        if (p1Var != null) {
            p1Var.a(false);
            this.J = null;
        }
        if (layout != null && clickableSpan != null) {
            p1Var2 = new p1(this, layout, clickableSpan, f);
        }
        this.J = p1Var2;
        if (clickableSpan instanceof eff) {
            String url = ((eff) clickableSpan).getURL();
            if (!url.startsWith("@") && !url.startsWith("#") && !url.startsWith("$") && !url.startsWith("/")) {
                return;
            }
            p1 p1Var3 = this.J;
            ProfileActivity profileActivity = ((qw8) this).i0.e;
            RectF rectF = ProfileActivity.o7;
            profileActivity.C3(url, p1Var3);
        } else if (clickableSpan instanceof URLSpan) {
            String url2 = ((URLSpan) clickableSpan).getURL();
            if (pm.I3(url2)) {
                sk.o0(this.L, url2, true, true, true, false, this.J, null, null);
                return;
            }
            j4h.s(getContext(), Uri.parse(url2), true, true, this.J);
        } else {
            clickableSpan.onClick(this);
        }
    }

    @Override
    public final void draw(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s1.draw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return false;
    }

    public final void e() {
        this.I.e(true);
        this.x = null;
        pm.r(this.b0);
        invalidate();
    }

    public final void f(String str, String str2, boolean z) {
        String str3;
        if (!TextUtils.isEmpty(str) && !TextUtils.equals(str, this.b)) {
            try {
                str3 = pm.U.matcher(str).replaceAll("\u200c");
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
            wx3.l(this.e, ave.N1.getFontMetricsInt(), false);
            int i = this.e0;
            if (i <= 0) {
                i = pm.q.x - pm.M(36.0f);
                this.e0 = i;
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
                a(this.e0, true);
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
            M = pm.M(20.0f);
        }
        int M2 = pm.M(16.0f) + M;
        if (this.h.getVisibility() == 0) {
            return pm.M(23.0f) + M2;
        }
        return M2;
    }

    public final void h() {
        ValueAnimator valueAnimator = this.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.d0 = null;
        }
        float f = this.c0;
        g();
        Typeface typeface = pm.a;
        this.d0 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ?? obj = new Object();
        obj.a = 0.0f;
        obj.b = 0.0f;
        this.d0.addUpdateListener(new k1(this, new AtomicReference(Float.valueOf(f)), f, 1.0f, (r1) obj));
        this.d0.addListener(new g0(this, (byte) 1));
        this.d0.setDuration(Math.abs(f - 1.0f) * 1250.0f * 2.0f);
        this.d0.start();
    }

    public final int i() {
        int i;
        int g = g();
        if (this.h.getVisibility() == 0) {
            i = pm.M(20.0f);
        } else {
            i = 0;
        }
        float min = Math.min(g0 + i, g());
        if (this.f0) {
            g = (int) pm.V1(min, g, this.c0);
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
                                spannableStringBuilder3.setSpan(new q1(this, clickableSpan, (byte) 0), spanStart, spanEnd, 33);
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
        a(View.MeasureSpec.getSize(i) - pm.M(36.0f), false);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i(), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s1.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setMoreButtonDisabled(boolean z) {
        this.U = z;
    }

    @Override
    public final void updateColors() {
        TextPaint textPaint = ave.N1;
        int i = ave.Rc;
        wue wueVar = this.M;
        int u0 = ave.u0(i, wueVar);
        RectF rectF = ProfileActivity.o7;
        textPaint.linkColor = u0;
        try {
            int u02 = ave.u0(ave.c6, wueVar);
            rq9 rq9Var = this.O;
            if (rq9Var != null && u02 != this.V) {
                this.V = u02;
                ave.G1(rq9Var, u02, true);
            }
            this.W.setColor(ave.u0(ave.X5, wueVar));
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
