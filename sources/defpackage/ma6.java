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
public final class ma6 extends FrameLayout implements tqb {
    public final oa6 E;
    public final di0 a;
    public final SpannableStringBuilder b;
    public final yh2 c;
    public final TextView d;
    public final yh2 e;
    public final TextView f;
    public final n1a h;
    public final ka6 n;
    public boolean r;
    public float s;
    public ValueAnimator w;
    public float x;
    public ValueAnimator y;

    public ma6(oa6 oa6Var, Context context) {
        super(context);
        int i;
        int i2;
        this.E = oa6Var;
        LinearLayout linearLayout = new LinearLayout(context);
        if (nd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        linearLayout.setGravity(i);
        linearLayout.setImportantForAccessibility(4);
        TextView textView = new TextView(context);
        ht2.t(textView, 1, 15.0f);
        int i3 = brb.L6;
        asb.X(textView, i3, null);
        if (nd6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2);
        textView.setText(nd6.N0("LiteBatteryTitle"));
        linearLayout.addView(textView, dve.r(-2, -2, 16));
        yh2 yh2Var = new yh2(context, true, false, false);
        yh2Var.w = brb.b0(hm.L(4.0f), brb.p1(0.15f, brb.w0(null, i3, false)));
        this.c = yh2Var;
        yh2Var.setTypeface(hm.o());
        yh2Var.setPadding(hm.L(5.33f), hm.L(2.0f), hm.L(5.33f), hm.L(2.0f));
        yh2Var.setTextSize(hm.L(12.0f));
        asb.U(yh2Var, i3, null);
        linearLayout.addView(yh2Var, dve.t(-2, 17, 16, 6, 1, 0, 0));
        addView(linearLayout, dve.d(-1, -2.0f, 55, 21.0f, 17.0f, 21.0f, 0.0f));
        n1a n1aVar = new n1a(null, context, true);
        this.h = n1aVar;
        n1aVar.setReportChanges(true);
        n1aVar.setDelegate(new ci4(this, (byte) 11));
        n1aVar.setProgress(ga6.c() / 100.0f);
        n1aVar.setImportantForAccessibility(2);
        addView(n1aVar, dve.d(-1, 44.0f, 48, 6.0f, 68.0f, 6.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setImportantForAccessibility(4);
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        int i4 = brb.y6;
        textView2.setTextColor(brb.w0(null, i4, false));
        textView2.setGravity(3);
        textView2.setText(nd6.M0(2131748596, null));
        frameLayout.addView(textView2, dve.e(-2, -2, 19));
        yh2 yh2Var2 = new yh2(this, context);
        this.e = yh2Var2;
        yh2Var2.b(0.45f, 240L, r53.h);
        yh2Var2.setGravity(1);
        yh2Var2.setTextSize(hm.L(13.0f));
        asb.U(yh2Var2, brb.n6, null);
        frameLayout.addView(yh2Var2, dve.e(-2, -2, 17));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("b");
        this.b = spannableStringBuilder;
        di0 di0Var = new di0();
        this.a = di0Var;
        di0Var.a = yh2Var2.getPaint();
        di0Var.f = hm.L(1.5f);
        di0Var.setBounds(hm.L(3.0f), hm.L(-20.0f), hm.L(23.0f), 0);
        spannableStringBuilder.setSpan(new ImageSpan(di0Var, 0), 0, spannableStringBuilder.length(), 33);
        TextView textView3 = new TextView(context);
        this.f = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(brb.w0(null, i4, false));
        textView3.setGravity(5);
        textView3.setText(nd6.M0(2131748595, null));
        frameLayout.addView(textView3, dve.e(-2, -2, 21));
        addView(frameLayout, dve.d(-1, -2.0f, 55, 21.0f, 52.0f, 21.0f, 0.0f));
        this.n = new ka6(this, (byte) 0);
        a();
    }

    public final void a() {
        int i;
        boolean z;
        float f;
        float f2;
        int c = ga6.c();
        yh2 yh2Var = this.e;
        yh2Var.a();
        if (c <= 0) {
            yh2Var.c(nd6.M0(2131748598, null), !nd6.a0, true);
        } else if (c >= 100) {
            yh2Var.c(nd6.M0(2131748597, null), !nd6.a0, true);
        } else {
            float f3 = c;
            this.a.a(true, f3 / 100.0f);
            yh2Var.c(hm.G2(nd6.M0(2131748589, null), TextUtils.concat(String.format("%d%% ", Integer.valueOf(Math.round(f3))), this.b), "%s"), !nd6.a0, true);
        }
        if (ga6.f()) {
            i = 2131748595;
        } else {
            i = 2131748596;
        }
        String upperCase = nd6.M0(i, null).toUpperCase();
        yh2 yh2Var2 = this.c;
        yh2Var2.setText(upperCase);
        if (c > 0 && c < 100) {
            z = true;
        } else {
            z = false;
        }
        float f4 = 0.0f;
        if (z != this.r) {
            this.r = z;
            yh2Var2.clearAnimation();
            ViewPropertyAnimator animate = yh2Var2.animate();
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            um8.t(animate.alpha(f2), r53.h, 220L);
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
                public final ma6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    byte b = r2;
                    ma6 ma6Var = this.b;
                    switch (b) {
                        case 0:
                            TextView textView = ma6Var.f;
                            int w0 = brb.w0(null, brb.y6, false);
                            int w02 = brb.w0(null, brb.n6, false);
                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            ma6Var.s = floatValue;
                            textView.setTextColor(co2.f(floatValue, w0, w02));
                            return;
                        default:
                            TextView textView2 = ma6Var.d;
                            int w03 = brb.w0(null, brb.y6, false);
                            int w04 = brb.w0(null, brb.n6, false);
                            float floatValue2 = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            ma6Var.x = floatValue2;
                            textView2.setTextColor(co2.f(floatValue2, w03, w04));
                            return;
                    }
                }
            });
            this.w.addListener(new la6(this, f, (byte) 0));
            this.w.setInterpolator(r53.h);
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
                public final ma6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                    byte b = r2;
                    ma6 ma6Var = this.b;
                    switch (b) {
                        case 0:
                            TextView textView = ma6Var.f;
                            int w0 = brb.w0(null, brb.y6, false);
                            int w02 = brb.w0(null, brb.n6, false);
                            float floatValue = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            ma6Var.s = floatValue;
                            textView.setTextColor(co2.f(floatValue, w0, w02));
                            return;
                        default:
                            TextView textView2 = ma6Var.d;
                            int w03 = brb.w0(null, brb.y6, false);
                            int w04 = brb.w0(null, brb.n6, false);
                            float floatValue2 = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            ma6Var.x = floatValue2;
                            textView2.setTextColor(co2.f(floatValue2, w03, w04));
                            return;
                    }
                }
            });
            this.y.addListener(new la6(this, f4, (byte) 1));
            this.y.setInterpolator(r53.h);
            this.y.setDuration(320L);
            this.y.start();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.y6));
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.n.onInitializeAccessibilityNodeInfo(this, accessibilityNodeInfo);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(112.0f), 1073741824));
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
                    textView.setTextColor(co2.f(this.s, brb.w0(null, brb.y6, false), brb.w0(null, brb.n6, false)));
                }
            } catch (Exception e) {
                fd4.g(e, true);
                return;
            }
        }
        TextView textView2 = this.d;
        if (textView2 != null && ((valueAnimator = this.y) == null || !valueAnimator.isRunning())) {
            textView2.setTextColor(co2.f(this.x, brb.w0(null, brb.y6, false), brb.w0(null, brb.n6, false)));
        }
        yh2 yh2Var = this.c;
        if (yh2Var != null) {
            yh2Var.invalidate();
        }
    }
}
