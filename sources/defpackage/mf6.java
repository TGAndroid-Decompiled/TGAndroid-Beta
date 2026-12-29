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
public final class mf6 extends FrameLayout implements rle {
    public final of6 H;
    public final cj0 a;
    public final SpannableStringBuilder b;
    public final mi2 c;
    public final TextView d;
    public final mi2 e;
    public final TextView f;
    public final w8a h;
    public final kf6 n;
    public boolean r;
    public float s;
    public ValueAnimator w;
    public float x;
    public ValueAnimator y;

    public mf6(of6 of6Var, Context context) {
        super(context);
        int i;
        int i2;
        this.H = of6Var;
        LinearLayout linearLayout = new LinearLayout(context);
        if (fj6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        linearLayout.setGravity(i);
        linearLayout.setImportantForAccessibility(4);
        TextView textView = new TextView(context);
        eu2.t(textView, 1, 15.0f);
        int i3 = yle.F6;
        ane.X(textView, i3, null);
        if (fj6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2);
        textView.setText(fj6.N0("LiteBatteryTitle"));
        linearLayout.addView(textView, euh.r(-2, -2, 16));
        mi2 mi2Var = new mi2(context, true, false, false);
        mi2Var.w = yle.Z(nm.M(4.0f), yle.q1(0.15f, yle.v0(null, i3, false)));
        this.c = mi2Var;
        mi2Var.setTypeface(nm.o());
        mi2Var.setPadding(nm.M(5.33f), nm.M(2.0f), nm.M(5.33f), nm.M(2.0f));
        mi2Var.setTextSize(nm.M(12.0f));
        ane.U(mi2Var, i3, null);
        linearLayout.addView(mi2Var, euh.t(-2, 17, 16, 6, 1, 0, 0));
        addView(linearLayout, euh.d(-1, -2.0f, 55, 21.0f, 17.0f, 21.0f, 0.0f));
        w8a w8aVar = new w8a(null, context, true);
        this.h = w8aVar;
        w8aVar.setReportChanges(true);
        w8aVar.setDelegate(new be3(this, (byte) 18));
        w8aVar.setProgress(tuh.c() / 100.0f);
        w8aVar.setImportantForAccessibility(2);
        addView(w8aVar, euh.d(-1, 44.0f, 48, 6.0f, 68.0f, 6.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setImportantForAccessibility(4);
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        int i4 = yle.s6;
        textView2.setTextColor(yle.v0(null, i4, false));
        textView2.setGravity(3);
        textView2.setText(fj6.M0(2131748510, null));
        frameLayout.addView(textView2, euh.e(-2, -2, 19));
        mi2 mi2Var2 = new mi2(this, context);
        this.e = mi2Var2;
        mi2Var2.b(0.45f, 240L, i63.h);
        mi2Var2.setGravity(1);
        mi2Var2.setTextSize(nm.M(13.0f));
        ane.U(mi2Var2, yle.h6, null);
        frameLayout.addView(mi2Var2, euh.e(-2, -2, 17));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("b");
        this.b = spannableStringBuilder;
        cj0 cj0Var = new cj0();
        this.a = cj0Var;
        cj0Var.a = mi2Var2.getPaint();
        cj0Var.f = nm.M(1.5f);
        cj0Var.setBounds(nm.M(3.0f), nm.M(-20.0f), nm.M(23.0f), 0);
        spannableStringBuilder.setSpan(new ImageSpan(cj0Var, 0), 0, spannableStringBuilder.length(), 33);
        TextView textView3 = new TextView(context);
        this.f = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(yle.v0(null, i4, false));
        textView3.setGravity(5);
        textView3.setText(fj6.M0(2131748509, null));
        frameLayout.addView(textView3, euh.e(-2, -2, 21));
        addView(frameLayout, euh.d(-1, -2.0f, 55, 21.0f, 52.0f, 21.0f, 0.0f));
        this.n = new kf6(this, (byte) 0);
        a();
    }

    public final void a() {
        int i;
        boolean z;
        float f;
        float f2;
        int c = tuh.c();
        mi2 mi2Var = this.e;
        mi2Var.a();
        if (c <= 0) {
            mi2Var.c(fj6.M0(2131748512, null), !fj6.a0, true);
        } else if (c >= 100) {
            mi2Var.c(fj6.M0(2131748511, null), !fj6.a0, true);
        } else {
            float f3 = c;
            this.a.a(true, f3 / 100.0f);
            mi2Var.c(nm.L2(fj6.M0(2131748503, null), TextUtils.concat(String.format("%d%% ", Integer.valueOf(Math.round(f3))), this.b), "%s"), !fj6.a0, true);
        }
        if (tuh.f()) {
            i = 2131748509;
        } else {
            i = 2131748510;
        }
        String upperCase = fj6.M0(i, null).toUpperCase();
        mi2 mi2Var2 = this.c;
        mi2Var2.setText(upperCase);
        if (c > 0 && c < 100) {
            z = true;
        } else {
            z = false;
        }
        float f4 = 0.0f;
        if (z != this.r) {
            this.r = z;
            mi2Var2.clearAnimation();
            ViewPropertyAnimator animate = mi2Var2.animate();
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            nu8.u(animate.alpha(f2), i63.h, 220L);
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
                public final mf6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    byte b = r2;
                    mf6 mf6Var = this.b;
                    switch (b) {
                        case 0:
                            TextView textView = mf6Var.f;
                            int v0 = yle.v0(null, yle.s6, false);
                            int v02 = yle.v0(null, yle.h6, false);
                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            mf6Var.s = floatValue;
                            textView.setTextColor(so2.f(floatValue, v0, v02));
                            return;
                        default:
                            TextView textView2 = mf6Var.d;
                            int v03 = yle.v0(null, yle.s6, false);
                            int v04 = yle.v0(null, yle.h6, false);
                            float floatValue2 = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            mf6Var.x = floatValue2;
                            textView2.setTextColor(so2.f(floatValue2, v03, v04));
                            return;
                    }
                }
            });
            this.w.addListener(new lf6(this, f, (byte) 0));
            this.w.setInterpolator(i63.h);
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
                public final mf6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                    byte b = r2;
                    mf6 mf6Var = this.b;
                    switch (b) {
                        case 0:
                            TextView textView = mf6Var.f;
                            int v0 = yle.v0(null, yle.s6, false);
                            int v02 = yle.v0(null, yle.h6, false);
                            float floatValue = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            mf6Var.s = floatValue;
                            textView.setTextColor(so2.f(floatValue, v0, v02));
                            return;
                        default:
                            TextView textView2 = mf6Var.d;
                            int v03 = yle.v0(null, yle.s6, false);
                            int v04 = yle.v0(null, yle.h6, false);
                            float floatValue2 = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            mf6Var.x = floatValue2;
                            textView2.setTextColor(so2.f(floatValue2, v03, v04));
                            return;
                    }
                }
            });
            this.y.addListener(new lf6(this, f4, (byte) 1));
            this.y.setInterpolator(i63.h);
            this.y.setDuration(320L);
            this.y.start();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.s6));
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.n.onInitializeAccessibilityNodeInfo(this, accessibilityNodeInfo);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(112.0f), 1073741824));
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
                    textView.setTextColor(so2.f(this.s, yle.v0(null, yle.s6, false), yle.v0(null, yle.h6, false)));
                }
            } catch (Exception e) {
                ug4.g(e, true);
                return;
            }
        }
        TextView textView2 = this.d;
        if (textView2 != null && ((valueAnimator = this.y) == null || !valueAnimator.isRunning())) {
            textView2.setTextColor(so2.f(this.x, yle.v0(null, yle.s6, false), yle.v0(null, yle.h6, false)));
        }
        mi2 mi2Var = this.c;
        if (mi2Var != null) {
            mi2Var.invalidate();
        }
    }
}
