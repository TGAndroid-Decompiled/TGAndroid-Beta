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
public final class sl6 extends FrameLayout implements w6c {
    public final ul6 H;
    public final yj0 a;
    public final SpannableStringBuilder b;
    public final fl2 c;
    public final TextView d;
    public final fl2 e;
    public final TextView f;
    public final dga h;
    public final ql6 n;
    public boolean r;
    public float s;
    public ValueAnimator w;
    public float x;
    public ValueAnimator y;

    public sl6(ul6 ul6Var, Context context) {
        super(context);
        int i;
        int i2;
        this.H = ul6Var;
        LinearLayout linearLayout = new LinearLayout(context);
        if (uo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        linearLayout.setGravity(i);
        linearLayout.setImportantForAccessibility(4);
        TextView textView = new TextView(context);
        yw2.t(textView, 1, 15.0f);
        int i3 = d7c.F6;
        f8c.X(textView, i3, null);
        if (uo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2);
        textView.setText(uo6.N0("LiteBatteryTitle"));
        linearLayout.addView(textView, eff.r(-2, -2, 16));
        fl2 fl2Var = new fl2(context, true, false, false);
        fl2Var.w = d7c.Z(cn.M(4.0f), d7c.q1(0.15f, d7c.v0(null, i3, false)));
        this.c = fl2Var;
        fl2Var.setTypeface(cn.o());
        fl2Var.setPadding(cn.M(5.33f), cn.M(2.0f), cn.M(5.33f), cn.M(2.0f));
        fl2Var.setTextSize(cn.M(12.0f));
        f8c.U(fl2Var, i3, null);
        linearLayout.addView(fl2Var, eff.t(-2, 17, 16, 6, 1, 0, 0));
        addView(linearLayout, eff.d(-1, -2.0f, 55, 21.0f, 17.0f, 21.0f, 0.0f));
        dga dgaVar = new dga(null, context, true);
        this.h = dgaVar;
        dgaVar.setReportChanges(true);
        dgaVar.setDelegate(new ci3(this));
        dgaVar.setProgress(ml6.c() / 100.0f);
        dgaVar.setImportantForAccessibility(2);
        addView(dgaVar, eff.d(-1, 44.0f, 48, 6.0f, 68.0f, 6.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setImportantForAccessibility(4);
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        int i4 = d7c.s6;
        textView2.setTextColor(d7c.v0(null, i4, false));
        textView2.setGravity(3);
        textView2.setText(uo6.M0(2131748513, null));
        frameLayout.addView(textView2, eff.e(-2, -2, 19));
        fl2 fl2Var2 = new fl2(this, context);
        this.e = fl2Var2;
        fl2Var2.b(0.45f, 240L, k93.h);
        fl2Var2.setGravity(1);
        fl2Var2.setTextSize(cn.M(13.0f));
        f8c.U(fl2Var2, d7c.h6, null);
        frameLayout.addView(fl2Var2, eff.e(-2, -2, 17));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("b");
        this.b = spannableStringBuilder;
        yj0 yj0Var = new yj0();
        this.a = yj0Var;
        yj0Var.a = fl2Var2.getPaint();
        yj0Var.f = cn.M(1.5f);
        yj0Var.setBounds(cn.M(3.0f), cn.M(-20.0f), cn.M(23.0f), 0);
        spannableStringBuilder.setSpan(new ImageSpan(yj0Var, 0), 0, spannableStringBuilder.length(), 33);
        TextView textView3 = new TextView(context);
        this.f = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(d7c.v0(null, i4, false));
        textView3.setGravity(5);
        textView3.setText(uo6.M0(2131748512, null));
        frameLayout.addView(textView3, eff.e(-2, -2, 21));
        addView(frameLayout, eff.d(-1, -2.0f, 55, 21.0f, 52.0f, 21.0f, 0.0f));
        this.n = new ql6(this, (byte) 0);
        a();
    }

    public final void a() {
        int i;
        boolean z;
        float f;
        float f2;
        int c = ml6.c();
        fl2 fl2Var = this.e;
        fl2Var.a();
        if (c <= 0) {
            fl2Var.c(uo6.M0(2131748515, null), !uo6.a0, true);
        } else if (c >= 100) {
            fl2Var.c(uo6.M0(2131748514, null), !uo6.a0, true);
        } else {
            float f3 = c;
            this.a.a(true, f3 / 100.0f);
            fl2Var.c(cn.K2(uo6.M0(2131748506, null), TextUtils.concat(String.format("%d%% ", Integer.valueOf(Math.round(f3))), this.b), "%s"), !uo6.a0, true);
        }
        if (ml6.f()) {
            i = 2131748512;
        } else {
            i = 2131748513;
        }
        String upperCase = uo6.M0(i, null).toUpperCase();
        fl2 fl2Var2 = this.c;
        fl2Var2.setText(upperCase);
        if (c > 0 && c < 100) {
            z = true;
        } else {
            z = false;
        }
        float f4 = 0.0f;
        if (z != this.r) {
            this.r = z;
            fl2Var2.clearAnimation();
            ViewPropertyAnimator animate = fl2Var2.animate();
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            k09.u(animate.alpha(f2), k93.h, 220L);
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
                public final sl6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    byte b = r2;
                    sl6 sl6Var = this.b;
                    switch (b) {
                        case 0:
                            TextView textView = sl6Var.f;
                            int v0 = d7c.v0(null, d7c.s6, false);
                            int v02 = d7c.v0(null, d7c.h6, false);
                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            sl6Var.s = floatValue;
                            textView.setTextColor(mr2.f(floatValue, v0, v02));
                            return;
                        default:
                            TextView textView2 = sl6Var.d;
                            int v03 = d7c.v0(null, d7c.s6, false);
                            int v04 = d7c.v0(null, d7c.h6, false);
                            float floatValue2 = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            sl6Var.x = floatValue2;
                            textView2.setTextColor(mr2.f(floatValue2, v03, v04));
                            return;
                    }
                }
            });
            this.w.addListener(new rl6(this, f, (byte) 0));
            this.w.setInterpolator(k93.h);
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
                public final sl6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                    byte b = r2;
                    sl6 sl6Var = this.b;
                    switch (b) {
                        case 0:
                            TextView textView = sl6Var.f;
                            int v0 = d7c.v0(null, d7c.s6, false);
                            int v02 = d7c.v0(null, d7c.h6, false);
                            float floatValue = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            sl6Var.s = floatValue;
                            textView.setTextColor(mr2.f(floatValue, v0, v02));
                            return;
                        default:
                            TextView textView2 = sl6Var.d;
                            int v03 = d7c.v0(null, d7c.s6, false);
                            int v04 = d7c.v0(null, d7c.h6, false);
                            float floatValue2 = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            sl6Var.x = floatValue2;
                            textView2.setTextColor(mr2.f(floatValue2, v03, v04));
                            return;
                    }
                }
            });
            this.y.addListener(new rl6(this, f4, (byte) 1));
            this.y.setInterpolator(k93.h);
            this.y.setDuration(320L);
            this.y.start();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.s6));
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
                    textView.setTextColor(mr2.f(this.s, d7c.v0(null, d7c.s6, false), d7c.v0(null, d7c.h6, false)));
                }
            } catch (Exception e) {
                rk4.g(e, true);
                return;
            }
        }
        TextView textView2 = this.d;
        if (textView2 != null && ((valueAnimator = this.y) == null || !valueAnimator.isRunning())) {
            textView2.setTextColor(mr2.f(this.x, d7c.v0(null, d7c.s6, false), d7c.v0(null, d7c.h6, false)));
        }
        fl2 fl2Var = this.c;
        if (fl2Var != null) {
            fl2Var.invalidate();
        }
    }
}
