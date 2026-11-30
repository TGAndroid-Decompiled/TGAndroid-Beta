package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class ua6 extends FrameLayout implements qrb {
    public final wa6 E;
    public final dh0 a;
    public final SpannableStringBuilder b;
    public final ah2 c;
    public final TextView d;
    public final ah2 e;
    public final TextView f;
    public final m2a h;
    public final sa6 n;
    public boolean r;
    public float s;
    public ValueAnimator w;
    public float x;
    public ValueAnimator y;

    public ua6(wa6 wa6Var, Context context) {
        super(context);
        int i;
        int i2;
        this.E = wa6Var;
        LinearLayout linearLayout = new LinearLayout(context);
        if (xd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        linearLayout.setGravity(i);
        linearLayout.setImportantForAccessibility(4);
        TextView textView = new TextView(context);
        ls2.s(textView, 1, 15.0f);
        int i3 = xrb.L6;
        vsb.X(textView, i3, null);
        if (xd6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2);
        textView.setText(xd6.N0("LiteBatteryTitle"));
        linearLayout.addView(textView, rwe.r(-2, -2, 16));
        ah2 ah2Var = new ah2(context, true, false, false);
        ah2Var.w = xrb.b0(hl.M(4.0f), xrb.p1(0.15f, xrb.w0(null, i3, false)));
        this.c = ah2Var;
        ah2Var.setTypeface(hl.o());
        ah2Var.setPadding(hl.M(5.33f), hl.M(2.0f), hl.M(5.33f), hl.M(2.0f));
        ah2Var.setTextSize(hl.M(12.0f));
        vsb.U(ah2Var, i3, null);
        linearLayout.addView(ah2Var, rwe.t(-2, 17, 16, 6, 1, 0, 0));
        addView(linearLayout, rwe.d(-1, -2.0f, 55, 21.0f, 17.0f, 21.0f, 0.0f));
        m2a m2aVar = new m2a(null, context, true);
        this.h = m2aVar;
        m2aVar.setReportChanges(true);
        m2aVar.setDelegate(new zh4(this, (byte) 11));
        m2aVar.setProgress(oa6.c() / 100.0f);
        m2aVar.setImportantForAccessibility(2);
        addView(m2aVar, rwe.d(-1, 44.0f, 48, 6.0f, 68.0f, 6.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setImportantForAccessibility(4);
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        int i4 = xrb.y6;
        textView2.setTextColor(xrb.w0(null, i4, false));
        textView2.setGravity(3);
        textView2.setText(xd6.M0(2131748620, null));
        frameLayout.addView(textView2, rwe.e(-2, -2, 19));
        ah2 ah2Var2 = new ah2(this, context);
        this.e = ah2Var2;
        ah2Var2.b(0.45f, 240L, v43.h);
        ah2Var2.setGravity(1);
        ah2Var2.setTextSize(hl.M(13.0f));
        vsb.U(ah2Var2, xrb.n6, null);
        frameLayout.addView(ah2Var2, rwe.e(-2, -2, 17));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("b");
        this.b = spannableStringBuilder;
        dh0 dh0Var = new dh0();
        this.a = dh0Var;
        dh0Var.a = ah2Var2.getPaint();
        dh0Var.f = hl.M(1.5f);
        dh0Var.setBounds(hl.M(3.0f), hl.M(-20.0f), hl.M(23.0f), 0);
        spannableStringBuilder.setSpan(new ImageSpan(dh0Var, 0), 0, spannableStringBuilder.length(), 33);
        TextView textView3 = new TextView(context);
        this.f = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(xrb.w0(null, i4, false));
        textView3.setGravity(5);
        textView3.setText(xd6.M0(2131748619, null));
        frameLayout.addView(textView3, rwe.e(-2, -2, 21));
        addView(frameLayout, rwe.d(-1, -2.0f, 55, 21.0f, 52.0f, 21.0f, 0.0f));
        this.n = new sa6(this, (byte) 0);
        a();
    }

    public final void a() {
        int i;
        boolean z;
        float f;
        float f2;
        int c = oa6.c();
        ah2 ah2Var = this.e;
        ah2Var.a();
        if (c <= 0) {
            ah2Var.c(xd6.M0(2131748622, null), !xd6.a0, true);
        } else if (c >= 100) {
            ah2Var.c(xd6.M0(2131748621, null), !xd6.a0, true);
        } else {
            float f3 = c;
            this.a.a(true, f3 / 100.0f);
            ah2Var.c(hl.H2(xd6.M0(2131748613, null), TextUtils.concat(String.format("%d%% ", Integer.valueOf(Math.round(f3))), this.b), "%s"), !xd6.a0, true);
        }
        if (oa6.f()) {
            i = 2131748619;
        } else {
            i = 2131748620;
        }
        String upperCase = xd6.M0(i, null).toUpperCase();
        ah2 ah2Var2 = this.c;
        ah2Var2.setText(upperCase);
        if (c > 0 && c < 100) {
            z = true;
        } else {
            z = false;
        }
        float f4 = 0.0f;
        if (z != this.r) {
            this.r = z;
            ah2Var2.clearAnimation();
            ViewPropertyAnimator animate = ah2Var2.animate();
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            tn8.t(animate.alpha(f2), v43.h, 220L);
        }
        if (c >= 100) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        if (this.s != f) {
            this.s = f;
            ValueAnimator valueAnimator = this.w;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.w = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s, f);
            this.w = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final ua6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    byte b = r2;
                    ua6 ua6Var = this.b;
                    switch (b) {
                        case 0:
                            TextView textView = ua6Var.f;
                            int w0 = xrb.w0(null, xrb.y6, false);
                            int w02 = xrb.w0(null, xrb.n6, false);
                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            ua6Var.s = floatValue;
                            textView.setTextColor(fn2.f(floatValue, w0, w02));
                            return;
                        default:
                            TextView textView2 = ua6Var.d;
                            int w03 = xrb.w0(null, xrb.y6, false);
                            int w04 = xrb.w0(null, xrb.n6, false);
                            float floatValue2 = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            ua6Var.x = floatValue2;
                            textView2.setTextColor(fn2.f(floatValue2, w03, w04));
                            return;
                    }
                }
            });
            this.w.addListener(new ta6(this, f, (byte) 0));
            this.w.setInterpolator(v43.h);
            this.w.setDuration(320L);
            this.w.start();
        }
        if (c <= 0) {
            f4 = 1.0f;
        }
        if (this.x != f4) {
            this.x = f4;
            ValueAnimator valueAnimator2 = this.y;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.y = null;
            }
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.x, f4);
            this.y = ofFloat2;
            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final ua6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                    byte b = r2;
                    ua6 ua6Var = this.b;
                    switch (b) {
                        case 0:
                            TextView textView = ua6Var.f;
                            int w0 = xrb.w0(null, xrb.y6, false);
                            int w02 = xrb.w0(null, xrb.n6, false);
                            float floatValue = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            ua6Var.s = floatValue;
                            textView.setTextColor(fn2.f(floatValue, w0, w02));
                            return;
                        default:
                            TextView textView2 = ua6Var.d;
                            int w03 = xrb.w0(null, xrb.y6, false);
                            int w04 = xrb.w0(null, xrb.n6, false);
                            float floatValue2 = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            ua6Var.x = floatValue2;
                            textView2.setTextColor(fn2.f(floatValue2, w03, w04));
                            return;
                    }
                }
            });
            this.y.addListener(new ta6(this, f4, (byte) 1));
            this.y.setInterpolator(v43.h);
            this.y.setDuration(320L);
            this.y.start();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.y6));
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.n.onInitializeAccessibilityNodeInfo(this, accessibilityNodeInfo);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(112.0f), 1073741824));
    }

    @Override
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        this.n.onPopulateAccessibilityEvent(this, accessibilityEvent);
    }

    @Override
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        return this.n.performAccessibilityAction(this, i, bundle);
    }

    @Override
    public final void updateColors() {
        ValueAnimator valueAnimator;
        TextView textView = this.f;
        if (textView != null) {
            try {
                ValueAnimator valueAnimator2 = this.w;
                if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
                    textView.setTextColor(fn2.f(this.s, xrb.w0(null, xrb.y6, false), xrb.w0(null, xrb.n6, false)));
                }
            } catch (Exception e) {
                ed4.g(e, true);
                return;
            }
        }
        TextView textView2 = this.d;
        if (textView2 != null && ((valueAnimator = this.y) == null || !valueAnimator.isRunning())) {
            textView2.setTextColor(fn2.f(this.x, xrb.w0(null, xrb.y6, false), xrb.w0(null, xrb.n6, false)));
        }
        ah2 ah2Var = this.c;
        if (ah2Var != null) {
            ah2Var.invalidate();
        }
    }
}
