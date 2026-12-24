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
public final class ul6 extends FrameLayout implements e8c {
    public final wl6 H;
    public final yj0 a;
    public final SpannableStringBuilder b;
    public final hl2 c;
    public final TextView d;
    public final hl2 e;
    public final TextView f;
    public final dha h;
    public final sl6 n;
    public boolean r;
    public float s;
    public ValueAnimator w;
    public float x;
    public ValueAnimator y;

    public ul6(wl6 wl6Var, Context context) {
        super(context);
        int i;
        int i2;
        this.H = wl6Var;
        LinearLayout linearLayout = new LinearLayout(context);
        if (xo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        linearLayout.setGravity(i);
        linearLayout.setImportantForAccessibility(4);
        TextView textView = new TextView(context);
        ax2.t(textView, 1, 15.0f);
        int i3 = l8c.F6;
        n9c.X(textView, i3, null);
        if (xo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2);
        textView.setText(xo6.N0("LiteBatteryTitle"));
        linearLayout.addView(textView, mgf.r(-2, -2, 16));
        hl2 hl2Var = new hl2(context, true, false, false);
        hl2Var.w = l8c.Z(cn.M(4.0f), l8c.q1(0.15f, l8c.v0(null, i3, false)));
        this.c = hl2Var;
        hl2Var.setTypeface(cn.o());
        hl2Var.setPadding(cn.M(5.33f), cn.M(2.0f), cn.M(5.33f), cn.M(2.0f));
        hl2Var.setTextSize(cn.M(12.0f));
        n9c.U(hl2Var, i3, null);
        linearLayout.addView(hl2Var, mgf.t(-2, 17, 16, 6, 1, 0, 0));
        addView(linearLayout, mgf.d(-1, -2.0f, 55, 21.0f, 17.0f, 21.0f, 0.0f));
        dha dhaVar = new dha(null, context, true);
        this.h = dhaVar;
        dhaVar.setReportChanges(true);
        dhaVar.setDelegate(new ei3(this));
        dhaVar.setProgress(ol6.c() / 100.0f);
        dhaVar.setImportantForAccessibility(2);
        addView(dhaVar, mgf.d(-1, 44.0f, 48, 6.0f, 68.0f, 6.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setImportantForAccessibility(4);
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        int i4 = l8c.s6;
        textView2.setTextColor(l8c.v0(null, i4, false));
        textView2.setGravity(3);
        textView2.setText(xo6.M0(2131748510, null));
        frameLayout.addView(textView2, mgf.e(-2, -2, 19));
        hl2 hl2Var2 = new hl2(this, context);
        this.e = hl2Var2;
        hl2Var2.b(0.45f, 240L, m93.h);
        hl2Var2.setGravity(1);
        hl2Var2.setTextSize(cn.M(13.0f));
        n9c.U(hl2Var2, l8c.h6, null);
        frameLayout.addView(hl2Var2, mgf.e(-2, -2, 17));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("b");
        this.b = spannableStringBuilder;
        yj0 yj0Var = new yj0();
        this.a = yj0Var;
        yj0Var.a = hl2Var2.getPaint();
        yj0Var.f = cn.M(1.5f);
        yj0Var.setBounds(cn.M(3.0f), cn.M(-20.0f), cn.M(23.0f), 0);
        spannableStringBuilder.setSpan(new ImageSpan(yj0Var, 0), 0, spannableStringBuilder.length(), 33);
        TextView textView3 = new TextView(context);
        this.f = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(l8c.v0(null, i4, false));
        textView3.setGravity(5);
        textView3.setText(xo6.M0(2131748509, null));
        frameLayout.addView(textView3, mgf.e(-2, -2, 21));
        addView(frameLayout, mgf.d(-1, -2.0f, 55, 21.0f, 52.0f, 21.0f, 0.0f));
        this.n = new sl6(this, (byte) 0);
        a();
    }

    public final void a() {
        int i;
        boolean z;
        float f;
        float f2;
        int c = ol6.c();
        hl2 hl2Var = this.e;
        hl2Var.a();
        if (c <= 0) {
            hl2Var.c(xo6.M0(2131748512, null), !xo6.a0, true);
        } else if (c >= 100) {
            hl2Var.c(xo6.M0(2131748511, null), !xo6.a0, true);
        } else {
            float f3 = c;
            this.a.a(true, f3 / 100.0f);
            hl2Var.c(cn.K2(xo6.M0(2131748503, null), TextUtils.concat(String.format("%d%% ", Integer.valueOf(Math.round(f3))), this.b), "%s"), !xo6.a0, true);
        }
        if (ol6.f()) {
            i = 2131748509;
        } else {
            i = 2131748510;
        }
        String upperCase = xo6.M0(i, null).toUpperCase();
        hl2 hl2Var2 = this.c;
        hl2Var2.setText(upperCase);
        if (c > 0 && c < 100) {
            z = true;
        } else {
            z = false;
        }
        float f4 = 0.0f;
        if (z != this.r) {
            this.r = z;
            hl2Var2.clearAnimation();
            ViewPropertyAnimator animate = hl2Var2.animate();
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            j19.u(animate.alpha(f2), m93.h, 220L);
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
                public final ul6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    byte b = r2;
                    ul6 ul6Var = this.b;
                    switch (b) {
                        case 0:
                            TextView textView = ul6Var.f;
                            int v0 = l8c.v0(null, l8c.s6, false);
                            int v02 = l8c.v0(null, l8c.h6, false);
                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            ul6Var.s = floatValue;
                            textView.setTextColor(or2.f(floatValue, v0, v02));
                            return;
                        default:
                            TextView textView2 = ul6Var.d;
                            int v03 = l8c.v0(null, l8c.s6, false);
                            int v04 = l8c.v0(null, l8c.h6, false);
                            float floatValue2 = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            ul6Var.x = floatValue2;
                            textView2.setTextColor(or2.f(floatValue2, v03, v04));
                            return;
                    }
                }
            });
            this.w.addListener(new tl6(this, f, (byte) 0));
            this.w.setInterpolator(m93.h);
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
                public final ul6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                    byte b = r2;
                    ul6 ul6Var = this.b;
                    switch (b) {
                        case 0:
                            TextView textView = ul6Var.f;
                            int v0 = l8c.v0(null, l8c.s6, false);
                            int v02 = l8c.v0(null, l8c.h6, false);
                            float floatValue = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            ul6Var.s = floatValue;
                            textView.setTextColor(or2.f(floatValue, v0, v02));
                            return;
                        default:
                            TextView textView2 = ul6Var.d;
                            int v03 = l8c.v0(null, l8c.s6, false);
                            int v04 = l8c.v0(null, l8c.h6, false);
                            float floatValue2 = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            ul6Var.x = floatValue2;
                            textView2.setTextColor(or2.f(floatValue2, v03, v04));
                            return;
                    }
                }
            });
            this.y.addListener(new tl6(this, f4, (byte) 1));
            this.y.setInterpolator(m93.h);
            this.y.setDuration(320L);
            this.y.start();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.s6));
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.n.onInitializeAccessibilityNodeInfo(this, accessibilityNodeInfo);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(112.0f), 1073741824));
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
                    textView.setTextColor(or2.f(this.s, l8c.v0(null, l8c.s6, false), l8c.v0(null, l8c.h6, false)));
                }
            } catch (Exception e) {
                tk4.g(e, true);
                return;
            }
        }
        TextView textView2 = this.d;
        if (textView2 != null && ((valueAnimator = this.y) == null || !valueAnimator.isRunning())) {
            textView2.setTextColor(or2.f(this.x, l8c.v0(null, l8c.s6, false), l8c.v0(null, l8c.h6, false)));
        }
        hl2 hl2Var = this.c;
        if (hl2Var != null) {
            hl2Var.invalidate();
        }
    }
}
