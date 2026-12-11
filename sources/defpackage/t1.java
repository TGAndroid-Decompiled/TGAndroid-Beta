package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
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
public abstract class t1 extends FrameLayout implements bwb {
    public static final PorterDuffXfermode i0 = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
    public static final int j0 = am.M(76.0f);
    public static final int k0 = -2146483649;
    public StaticLayout E;
    public final ec6 F;
    public q1 G;
    public pg6 H;
    public final e I;
    public final ez8 J;
    public final FrameLayout K;
    public final pg0 L;
    public StaticLayout M;
    public StaticLayout[] N;
    public int O;
    public Point[] P;
    public boolean Q;
    public boolean R;
    public int S;
    public final Paint T;
    public final Paint U;
    public LinearGradient V;
    public LinearGradient W;
    public StaticLayout a;
    public int a0;
    public String b;
    public int b0;
    public int c;
    public final float c0;
    public int d;
    public final p1 d0;
    public SpannableStringBuilder e;
    public float e0;
    public SpannableStringBuilder f;
    public ValueAnimator f0;
    public int g0;
    public final TextView h;
    public boolean h0;
    public final m1 n;
    public final FrameLayout r;
    public final FrameLayout s;
    public final Drawable w;
    public ic6 x;
    public float y;

    public t1(Context context, e eVar, ez8 ez8Var) {
        super(context);
        int i;
        new xb6(true);
        this.N = null;
        this.O = -1;
        this.Q = false;
        Paint paint = new Paint();
        this.T = paint;
        this.U = new Paint();
        this.c0 = am.M(3.0f);
        this.d0 = new p1(this, (byte) 0);
        this.e0 = 0.0f;
        this.g0 = 0;
        this.h0 = false;
        this.J = ez8Var;
        this.I = eVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.K = frameLayout;
        frameLayout.setImportantForAccessibility(2);
        this.F = new ec6(frameLayout);
        this.L = jwb.Y(jwb.w0(jwb.i6, ez8Var), 0, 0);
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setVisibility(8);
        hxb.X(textView, jwb.z6, ez8Var);
        zr8.w(textView, 1, 13.0f, 1, 1);
        textView.setSingleLine(true);
        if (jh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i);
        textView.setImportantForAccessibility(2);
        textView.setFocusable(false);
        frameLayout.addView(textView, b1f.d(-2, -2.0f, (jh6.a0 ? 5 : 3) | 80, 18.0f, 0.0f, 18.0f, 10.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        Drawable e = j10.e(context, 2131231231);
        int i2 = jwb.d6;
        hxb.x(this, e, i2, ez8Var, PorterDuff.Mode.SRC_ATOP);
        frameLayout2.setBackground(e);
        addView(frameLayout2, b1f.d(-1, 12.0f, 87, 16.0f, 0.0f, 16.0f, 0.0f));
        addView(frameLayout, b1f.e(-1, -1, 55));
        ?? textView2 = new TextView(context);
        textView2.a = false;
        this.n = textView2;
        hxb.X(textView2, jwb.n6, ez8Var);
        textView2.setTextSize(1, 16.0f);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setText(jh6.M0(2131751420, null));
        textView2.setOnClickListener(new k1(this, (byte) 0));
        textView2.setPadding(am.M(2.0f), 0, am.M(2.0f), 0);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.r = frameLayout3;
        Drawable e2 = j10.e(context, 2131231232);
        this.w = e2;
        hxb.x(this, e2, i2, ez8Var, PorterDuff.Mode.MULTIPLY);
        frameLayout3.setBackground(e2);
        frameLayout3.setPadding(am.M(4.0f) + frameLayout3.getPaddingLeft(), am.M(1.0f), 0, am.M(3.0f));
        frameLayout3.addView((View) textView2, b1f.c(-2.0f, -2));
        addView(frameLayout3, b1f.d(-2, -2.0f, 85, 18.0f - (frameLayout3.getPaddingLeft() / am.p), 0.0f, 18.0f - (frameLayout3.getPaddingRight() / am.p), 6.0f));
        paint.setColor(jwb.w0(i2, ez8Var));
        setWillNotDraw(false);
    }

    public static StaticLayout c(int i, CharSequence charSequence) {
        Layout.Alignment alignment;
        if (Build.VERSION.SDK_INT >= 24) {
            StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), jwb.P1, Math.max(1, i)).setBreakStrategy(0).setHyphenationFrequency(0);
            if (jh6.a0) {
                alignment = u8b.a();
            } else {
                Layout.Alignment[] alignmentArr = u8b.a;
                if (alignmentArr.length >= 5) {
                    alignment = alignmentArr[3];
                } else {
                    alignment = Layout.Alignment.ALIGN_NORMAL;
                }
            }
            return hyphenationFrequency.setAlignment(alignment).build();
        }
        return new StaticLayout(charSequence, jwb.P1, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
    }

    private void setHeight(int i) {
        lf9 lf9Var = (lf9) getLayoutParams();
        boolean z = true;
        if (lf9Var == null) {
            if (getMinimumHeight() == 0) {
                getHeight();
            } else {
                getMinimumHeight();
            }
            lf9Var = new lf9(-1, i);
        } else {
            if (((ViewGroup.MarginLayoutParams) lf9Var).height == i) {
                z = false;
            }
            ((ViewGroup.MarginLayoutParams) lf9Var).height = i;
        }
        if (z) {
            setLayoutParams(lf9Var);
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
            this.h0 = false;
        }
        SpannableStringBuilder spannableStringBuilder = this.e;
        FrameLayout frameLayout = this.K;
        m1 m1Var = this.n;
        if (spannableStringBuilder != null && (i != this.g0 || z)) {
            StaticLayout c = c(i, spannableStringBuilder);
            this.a = c;
            if (c.getLineCount() >= 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.h0 = z2;
            int lineCount = this.a.getLineCount();
            FrameLayout frameLayout2 = this.r;
            if (lineCount >= 3 && this.h0) {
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
                float f2 = this.c0;
                if (z4) {
                    f = f2;
                } else {
                    f = 0.0f;
                }
                float f3 = lineRight + f;
                this.O = -1;
                if (frameLayout2.getMeasuredWidth() <= 0) {
                    int i5 = k0;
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
                    this.h0 = false;
                }
            }
            if (!this.h0) {
                this.M = null;
                this.N = null;
            }
            this.g0 = i;
            frameLayout.setMinimumHeight(g());
            if (this.h0 && this.M != null) {
                if (this.h.getVisibility() == 0) {
                    i2 = am.M(20.0f);
                } else {
                    i2 = 0;
                }
                int min = Math.min(j0 + i2, g()) - am.M(8.0f);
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
        if (!this.h0) {
            i3 = 8;
        }
        m1Var.setVisibility(i3);
        if (!this.h0 && frameLayout.getBackground() == null) {
            frameLayout.setBackground(this.L);
        }
        if (this.h0 && this.e0 < 1.0f && frameLayout.getBackground() != null) {
            frameLayout.setBackground(null);
        }
    }

    public final ic6 b(StaticLayout staticLayout, int i, int i2, int i3, int i4) {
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
                if (clickableSpanArr.length != 0 && !am.D1()) {
                    ic6 ic6Var = new ic6(clickableSpanArr[0], this.J, i3, i4, 0);
                    int w0 = jwb.w0(jwb.Ce, this.J);
                    RectF rectF = ProfileActivity.s7;
                    ic6Var.d(w0);
                    int spanStart = spannable.getSpanStart(clickableSpanArr[0]);
                    int spanEnd = spannable.getSpanEnd(clickableSpanArr[0]);
                    xb6 b = ic6Var.b();
                    float f2 = i2;
                    this.y = f2;
                    b.d(staticLayout, spanStart, f2);
                    staticLayout.getSelectionPath(spanStart, spanEnd, b);
                    return ic6Var;
                }
                return null;
            }
            return null;
        } catch (Exception e) {
            lf4.g(e, true);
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
        if (clickableSpan instanceof kgc) {
            String url = ((kgc) clickableSpan).getURL();
            if (!url.startsWith("@") && !url.startsWith("#") && !url.startsWith("$") && !url.startsWith("/")) {
                return;
            }
            q1 q1Var3 = this.G;
            ProfileActivity profileActivity = ((oz8) this).l0.f;
            RectF rectF = ProfileActivity.s7;
            profileActivity.q3(url, q1Var3);
        } else if (clickableSpan instanceof URLSpan) {
            String url2 = ((URLSpan) clickableSpan).getURL();
            if (am.G3(url2)) {
                ck.o0(this.I, url2, true, true, true, false, this.G, null, null);
                return;
            }
            v11.s(getContext(), Uri.parse(url2), true, true, this.G);
        } else {
            clickableSpan.onClick(this);
        }
    }

    @Override
    public final void draw(android.graphics.Canvas r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t1.draw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return false;
    }

    public final void e() {
        this.F.e(true);
        this.x = null;
        am.r(this.d0);
        invalidate();
    }

    public final void f(String str, String str2, boolean z) {
        String str3;
        if (!TextUtils.isEmpty(str) && !TextUtils.equals(str, this.b)) {
            try {
                str3 = am.U.matcher(str).replaceAll("\u200c");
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
            ca7.e(false, spannableStringBuilder, false, false, !z);
            ay3.l(this.e, jwb.P1.getFontMetricsInt(), false);
            int i = this.g0;
            if (i <= 0) {
                i = am.q.x - am.M(36.0f);
                this.g0 = i;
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
                a(this.g0, true);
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
            M = am.M(20.0f);
        }
        int M2 = am.M(16.0f) + M;
        if (this.h.getVisibility() == 0) {
            return am.M(23.0f) + M2;
        }
        return M2;
    }

    public final void h() {
        ValueAnimator valueAnimator = this.f0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f0 = null;
        }
        float f = this.e0;
        g();
        Typeface typeface = am.a;
        this.f0 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ?? obj = new Object();
        obj.a = 0.0f;
        obj.b = 0.0f;
        this.f0.addUpdateListener(new l1(this, new AtomicReference(Float.valueOf(f)), f, 1.0f, (s1) obj));
        this.f0.addListener(new h0(this, (byte) 1));
        this.f0.setDuration(Math.abs(f - 1.0f) * 1250.0f * 2.0f);
        this.f0.start();
    }

    public final int i() {
        int i;
        int g = g();
        if (this.h.getVisibility() == 0) {
            i = am.M(20.0f);
        } else {
            i = 0;
        }
        float min = Math.min(j0 + i, g());
        if (this.h0) {
            g = (int) am.U1(min, g, this.e0);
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
        a(View.MeasureSpec.getSize(i) - am.M(36.0f), false);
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
        TextPaint textPaint = jwb.P1;
        int i = jwb.Xc;
        ez8 ez8Var = this.J;
        int w0 = jwb.w0(i, ez8Var);
        RectF rectF = ProfileActivity.s7;
        textPaint.linkColor = w0;
        try {
            int w02 = jwb.w0(jwb.i6, ez8Var);
            pg0 pg0Var = this.L;
            if (pg0Var != null && w02 != this.S) {
                this.S = w02;
                jwb.H1(pg0Var, w02, true);
            }
            this.T.setColor(jwb.w0(jwb.d6, ez8Var));
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
