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
public final class ef6 extends FrameLayout implements vxb {
    public final gf6 E;
    public final mi0 a;
    public final SpannableStringBuilder b;
    public final bj2 c;
    public final TextView d;
    public final bj2 e;
    public final TextView f;
    public final s7a h;
    public final cf6 n;
    public boolean r;
    public float s;
    public ValueAnimator w;
    public float x;
    public ValueAnimator y;

    public ef6(gf6 gf6Var, Context context) {
        super(context);
        int i;
        int i2;
        this.E = gf6Var;
        LinearLayout linearLayout = new LinearLayout(context);
        if (hi6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        linearLayout.setGravity(i);
        linearLayout.setImportantForAccessibility(4);
        TextView textView = new TextView(context);
        zu2.r(textView, 1, 15.0f);
        int i3 = cyb.F6;
        ezb.X(textView, i3, null);
        if (hi6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2);
        textView.setText(hi6.N0("LiteBatteryTitle"));
        linearLayout.addView(textView, h3f.r(-2, -2, 16));
        bj2 bj2Var = new bj2(context, true, false, false);
        bj2Var.w = cyb.Y(bm.M(4.0f), cyb.p1(0.15f, cyb.v0(null, i3, false)));
        this.c = bj2Var;
        bj2Var.setTypeface(bm.o());
        bj2Var.setPadding(bm.M(5.33f), bm.M(2.0f), bm.M(5.33f), bm.M(2.0f));
        bj2Var.setTextSize(bm.M(12.0f));
        ezb.U(bj2Var, i3, null);
        linearLayout.addView(bj2Var, h3f.t(-2, 17, 16, 6, 1, 0, 0));
        addView(linearLayout, h3f.d(-1, -2.0f, 55, 21.0f, 17.0f, 21.0f, 0.0f));
        s7a s7aVar = new s7a(null, context, true);
        this.h = s7aVar;
        s7aVar.setReportChanges(true);
        s7aVar.setDelegate(new pd3(this, (byte) 18));
        s7aVar.setProgress(ye6.c() / 100.0f);
        s7aVar.setImportantForAccessibility(2);
        addView(s7aVar, h3f.d(-1, 44.0f, 48, 6.0f, 68.0f, 6.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setImportantForAccessibility(4);
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        int i4 = cyb.s6;
        textView2.setTextColor(cyb.v0(null, i4, false));
        textView2.setGravity(3);
        textView2.setText(hi6.M0(2131748592, null));
        frameLayout.addView(textView2, h3f.e(-2, -2, 19));
        bj2 bj2Var2 = new bj2(this, context);
        this.e = bj2Var2;
        bj2Var2.b(0.45f, 240L, f73.h);
        bj2Var2.setGravity(1);
        bj2Var2.setTextSize(bm.M(13.0f));
        ezb.U(bj2Var2, cyb.h6, null);
        frameLayout.addView(bj2Var2, h3f.e(-2, -2, 17));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("b");
        this.b = spannableStringBuilder;
        mi0 mi0Var = new mi0();
        this.a = mi0Var;
        mi0Var.a = bj2Var2.getPaint();
        mi0Var.f = bm.M(1.5f);
        mi0Var.setBounds(bm.M(3.0f), bm.M(-20.0f), bm.M(23.0f), 0);
        spannableStringBuilder.setSpan(new ImageSpan(mi0Var, 0), 0, spannableStringBuilder.length(), 33);
        TextView textView3 = new TextView(context);
        this.f = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(cyb.v0(null, i4, false));
        textView3.setGravity(5);
        textView3.setText(hi6.M0(2131748591, null));
        frameLayout.addView(textView3, h3f.e(-2, -2, 21));
        addView(frameLayout, h3f.d(-1, -2.0f, 55, 21.0f, 52.0f, 21.0f, 0.0f));
        this.n = new cf6(this, (byte) 0);
        a();
    }

    public final void a() {
        int i;
        boolean z;
        float f;
        float f2;
        int c = ye6.c();
        bj2 bj2Var = this.e;
        bj2Var.a();
        if (c <= 0) {
            bj2Var.c(hi6.M0(2131748594, null), !hi6.a0, true);
        } else if (c >= 100) {
            bj2Var.c(hi6.M0(2131748593, null), !hi6.a0, true);
        } else {
            float f3 = c;
            this.a.a(true, f3 / 100.0f);
            bj2Var.c(bm.J2(hi6.M0(2131748585, null), TextUtils.concat(String.format("%d%% ", Integer.valueOf(Math.round(f3))), this.b), "%s"), !hi6.a0, true);
        }
        if (ye6.f()) {
            i = 2131748591;
        } else {
            i = 2131748592;
        }
        String upperCase = hi6.M0(i, null).toUpperCase();
        bj2 bj2Var2 = this.c;
        bj2Var2.setText(upperCase);
        if (c > 0 && c < 100) {
            z = true;
        } else {
            z = false;
        }
        float f4 = 0.0f;
        if (z != this.r) {
            this.r = z;
            bj2Var2.clearAnimation();
            ViewPropertyAnimator animate = bj2Var2.animate();
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            ct8.u(animate.alpha(f2), f73.h, 220L);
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
                public final ef6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    byte b = r2;
                    ef6 ef6Var = this.b;
                    switch (b) {
                        case 0:
                            TextView textView = ef6Var.f;
                            int v0 = cyb.v0(null, cyb.s6, false);
                            int v02 = cyb.v0(null, cyb.h6, false);
                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            ef6Var.s = floatValue;
                            textView.setTextColor(hp2.f(floatValue, v0, v02));
                            return;
                        default:
                            TextView textView2 = ef6Var.d;
                            int v03 = cyb.v0(null, cyb.s6, false);
                            int v04 = cyb.v0(null, cyb.h6, false);
                            float floatValue2 = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            ef6Var.x = floatValue2;
                            textView2.setTextColor(hp2.f(floatValue2, v03, v04));
                            return;
                    }
                }
            });
            this.w.addListener(new df6(this, f, (byte) 0));
            this.w.setInterpolator(f73.h);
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
                public final ef6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                    byte b = r2;
                    ef6 ef6Var = this.b;
                    switch (b) {
                        case 0:
                            TextView textView = ef6Var.f;
                            int v0 = cyb.v0(null, cyb.s6, false);
                            int v02 = cyb.v0(null, cyb.h6, false);
                            float floatValue = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            ef6Var.s = floatValue;
                            textView.setTextColor(hp2.f(floatValue, v0, v02));
                            return;
                        default:
                            TextView textView2 = ef6Var.d;
                            int v03 = cyb.v0(null, cyb.s6, false);
                            int v04 = cyb.v0(null, cyb.h6, false);
                            float floatValue2 = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            ef6Var.x = floatValue2;
                            textView2.setTextColor(hp2.f(floatValue2, v03, v04));
                            return;
                    }
                }
            });
            this.y.addListener(new df6(this, f4, (byte) 1));
            this.y.setInterpolator(f73.h);
            this.y.setDuration(320L);
            this.y.start();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.s6));
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.n.onInitializeAccessibilityNodeInfo(this, accessibilityNodeInfo);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(112.0f), 1073741824));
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
                    textView.setTextColor(hp2.f(this.s, cyb.v0(null, cyb.s6, false), cyb.v0(null, cyb.h6, false)));
                }
            } catch (Exception e) {
                bg4.g(e, true);
                return;
            }
        }
        TextView textView2 = this.d;
        if (textView2 != null && ((valueAnimator = this.y) == null || !valueAnimator.isRunning())) {
            textView2.setTextColor(hp2.f(this.x, cyb.v0(null, cyb.s6, false), cyb.v0(null, cyb.h6, false)));
        }
        bj2 bj2Var = this.c;
        if (bj2Var != null) {
            bj2Var.invalidate();
        }
    }
}
