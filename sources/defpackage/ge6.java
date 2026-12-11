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
public final class ge6 extends FrameLayout implements bwb {
    public final ie6 E;
    public final mi0 a;
    public final SpannableStringBuilder b;
    public final pi2 c;
    public final TextView d;
    public final pi2 e;
    public final TextView f;
    public final l6a h;
    public final ee6 n;
    public boolean r;
    public float s;
    public ValueAnimator w;
    public float x;
    public ValueAnimator y;

    public ge6(ie6 ie6Var, Context context) {
        super(context);
        int i;
        int i2;
        this.E = ie6Var;
        LinearLayout linearLayout = new LinearLayout(context);
        if (jh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        linearLayout.setGravity(i);
        linearLayout.setImportantForAccessibility(4);
        TextView textView = new TextView(context);
        ku2.s(textView, 1, 15.0f);
        int i3 = jwb.L6;
        hxb.X(textView, i3, null);
        if (jh6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2);
        textView.setText(jh6.N0("LiteBatteryTitle"));
        linearLayout.addView(textView, b1f.r(-2, -2, 16));
        pi2 pi2Var = new pi2(context, true, false, false);
        pi2Var.w = jwb.b0(am.M(4.0f), jwb.r1(0.15f, jwb.x0(null, i3, false)));
        this.c = pi2Var;
        pi2Var.setTypeface(am.o());
        pi2Var.setPadding(am.M(5.33f), am.M(2.0f), am.M(5.33f), am.M(2.0f));
        pi2Var.setTextSize(am.M(12.0f));
        hxb.U(pi2Var, i3, null);
        linearLayout.addView(pi2Var, b1f.t(-2, 17, 16, 6, 1, 0, 0));
        addView(linearLayout, b1f.d(-1, -2.0f, 55, 21.0f, 17.0f, 21.0f, 0.0f));
        l6a l6aVar = new l6a(null, context, true);
        this.h = l6aVar;
        l6aVar.setReportChanges(true);
        l6aVar.setDelegate(new w64(this, (byte) 15));
        l6aVar.setProgress(ae6.c() / 100.0f);
        l6aVar.setImportantForAccessibility(2);
        addView(l6aVar, b1f.d(-1, 44.0f, 48, 6.0f, 68.0f, 6.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setImportantForAccessibility(4);
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        int i4 = jwb.y6;
        textView2.setTextColor(jwb.x0(null, i4, false));
        textView2.setGravity(3);
        textView2.setText(jh6.M0(2131748601, null));
        frameLayout.addView(textView2, b1f.e(-2, -2, 19));
        pi2 pi2Var2 = new pi2(this, context);
        this.e = pi2Var2;
        pi2Var2.b(0.45f, 240L, r63.h);
        pi2Var2.setGravity(1);
        pi2Var2.setTextSize(am.M(13.0f));
        hxb.U(pi2Var2, jwb.n6, null);
        frameLayout.addView(pi2Var2, b1f.e(-2, -2, 17));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("b");
        this.b = spannableStringBuilder;
        mi0 mi0Var = new mi0();
        this.a = mi0Var;
        mi0Var.a = pi2Var2.getPaint();
        mi0Var.f = am.M(1.5f);
        mi0Var.setBounds(am.M(3.0f), am.M(-20.0f), am.M(23.0f), 0);
        spannableStringBuilder.setSpan(new ImageSpan(mi0Var, 0), 0, spannableStringBuilder.length(), 33);
        TextView textView3 = new TextView(context);
        this.f = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(jwb.x0(null, i4, false));
        textView3.setGravity(5);
        textView3.setText(jh6.M0(2131748600, null));
        frameLayout.addView(textView3, b1f.e(-2, -2, 21));
        addView(frameLayout, b1f.d(-1, -2.0f, 55, 21.0f, 52.0f, 21.0f, 0.0f));
        this.n = new ee6(this, (byte) 0);
        a();
    }

    public final void a() {
        int i;
        boolean z;
        float f;
        float f2;
        int c = ae6.c();
        pi2 pi2Var = this.e;
        pi2Var.a();
        if (c <= 0) {
            pi2Var.c(jh6.M0(2131748603, null), !jh6.a0, true);
        } else if (c >= 100) {
            pi2Var.c(jh6.M0(2131748602, null), !jh6.a0, true);
        } else {
            float f3 = c;
            this.a.a(true, f3 / 100.0f);
            pi2Var.c(am.J2(jh6.M0(2131748594, null), TextUtils.concat(String.format("%d%% ", Integer.valueOf(Math.round(f3))), this.b), "%s"), !jh6.a0, true);
        }
        if (ae6.f()) {
            i = 2131748600;
        } else {
            i = 2131748601;
        }
        String upperCase = jh6.M0(i, null).toUpperCase();
        pi2 pi2Var2 = this.c;
        pi2Var2.setText(upperCase);
        if (c > 0 && c < 100) {
            z = true;
        } else {
            z = false;
        }
        float f4 = 0.0f;
        if (z != this.r) {
            this.r = z;
            pi2Var2.clearAnimation();
            ViewPropertyAnimator animate = pi2Var2.animate();
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            zr8.t(animate.alpha(f2), r63.h, 220L);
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
                public final ge6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    byte b = r2;
                    ge6 ge6Var = this.b;
                    switch (b) {
                        case 0:
                            TextView textView = ge6Var.f;
                            int x0 = jwb.x0(null, jwb.y6, false);
                            int x02 = jwb.x0(null, jwb.n6, false);
                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            ge6Var.s = floatValue;
                            textView.setTextColor(vo2.f(floatValue, x0, x02));
                            return;
                        default:
                            TextView textView2 = ge6Var.d;
                            int x03 = jwb.x0(null, jwb.y6, false);
                            int x04 = jwb.x0(null, jwb.n6, false);
                            float floatValue2 = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            ge6Var.x = floatValue2;
                            textView2.setTextColor(vo2.f(floatValue2, x03, x04));
                            return;
                    }
                }
            });
            this.w.addListener(new fe6(this, f, (byte) 0));
            this.w.setInterpolator(r63.h);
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
                public final ge6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                    byte b = r2;
                    ge6 ge6Var = this.b;
                    switch (b) {
                        case 0:
                            TextView textView = ge6Var.f;
                            int x0 = jwb.x0(null, jwb.y6, false);
                            int x02 = jwb.x0(null, jwb.n6, false);
                            float floatValue = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            ge6Var.s = floatValue;
                            textView.setTextColor(vo2.f(floatValue, x0, x02));
                            return;
                        default:
                            TextView textView2 = ge6Var.d;
                            int x03 = jwb.x0(null, jwb.y6, false);
                            int x04 = jwb.x0(null, jwb.n6, false);
                            float floatValue2 = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            ge6Var.x = floatValue2;
                            textView2.setTextColor(vo2.f(floatValue2, x03, x04));
                            return;
                    }
                }
            });
            this.y.addListener(new fe6(this, f4, (byte) 1));
            this.y.setInterpolator(r63.h);
            this.y.setDuration(320L);
            this.y.start();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.y6));
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.n.onInitializeAccessibilityNodeInfo(this, accessibilityNodeInfo);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(112.0f), 1073741824));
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
                    textView.setTextColor(vo2.f(this.s, jwb.x0(null, jwb.y6, false), jwb.x0(null, jwb.n6, false)));
                }
            } catch (Exception e) {
                lf4.g(e, true);
                return;
            }
        }
        TextView textView2 = this.d;
        if (textView2 != null && ((valueAnimator = this.y) == null || !valueAnimator.isRunning())) {
            textView2.setTextColor(vo2.f(this.x, jwb.x0(null, jwb.y6, false), jwb.x0(null, jwb.n6, false)));
        }
        pi2 pi2Var = this.c;
        if (pi2Var != null) {
            pi2Var.invalidate();
        }
    }
}
