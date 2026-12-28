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
public final class if6 extends FrameLayout implements tie {
    public final kf6 H;
    public final cj0 a;
    public final SpannableStringBuilder b;
    public final li2 c;
    public final TextView d;
    public final li2 e;
    public final TextView f;
    public final a7a h;
    public final gf6 n;
    public boolean r;
    public float s;
    public ValueAnimator w;
    public float x;
    public ValueAnimator y;

    public if6(kf6 kf6Var, Context context) {
        super(context);
        int i;
        int i2;
        this.H = kf6Var;
        LinearLayout linearLayout = new LinearLayout(context);
        if (ki6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        linearLayout.setGravity(i);
        linearLayout.setImportantForAccessibility(4);
        TextView textView = new TextView(context);
        du2.t(textView, 1, 15.0f);
        int i3 = aje.F6;
        cke.X(textView, i3, null);
        if (ki6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2);
        textView.setText(ki6.N0("LiteBatteryTitle"));
        linearLayout.addView(textView, nqh.r(-2, -2, 16));
        li2 li2Var = new li2(context, true, false, false);
        li2Var.w = aje.Z(nm.M(4.0f), aje.q1(0.15f, aje.v0(null, i3, false)));
        this.c = li2Var;
        li2Var.setTypeface(nm.o());
        li2Var.setPadding(nm.M(5.33f), nm.M(2.0f), nm.M(5.33f), nm.M(2.0f));
        li2Var.setTextSize(nm.M(12.0f));
        cke.U(li2Var, i3, null);
        linearLayout.addView(li2Var, nqh.t(-2, 17, 16, 6, 1, 0, 0));
        addView(linearLayout, nqh.d(-1, -2.0f, 55, 21.0f, 17.0f, 21.0f, 0.0f));
        a7a a7aVar = new a7a(null, context, true);
        this.h = a7aVar;
        a7aVar.setReportChanges(true);
        a7aVar.setDelegate(new ae3(this, (byte) 18));
        a7aVar.setProgress(crh.c() / 100.0f);
        a7aVar.setImportantForAccessibility(2);
        addView(a7aVar, nqh.d(-1, 44.0f, 48, 6.0f, 68.0f, 6.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setImportantForAccessibility(4);
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        int i4 = aje.s6;
        textView2.setTextColor(aje.v0(null, i4, false));
        textView2.setGravity(3);
        textView2.setText(ki6.M0(2131748513, null));
        frameLayout.addView(textView2, nqh.e(-2, -2, 19));
        li2 li2Var2 = new li2(this, context);
        this.e = li2Var2;
        li2Var2.b(0.45f, 240L, h63.h);
        li2Var2.setGravity(1);
        li2Var2.setTextSize(nm.M(13.0f));
        cke.U(li2Var2, aje.h6, null);
        frameLayout.addView(li2Var2, nqh.e(-2, -2, 17));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("b");
        this.b = spannableStringBuilder;
        cj0 cj0Var = new cj0();
        this.a = cj0Var;
        cj0Var.a = li2Var2.getPaint();
        cj0Var.f = nm.M(1.5f);
        cj0Var.setBounds(nm.M(3.0f), nm.M(-20.0f), nm.M(23.0f), 0);
        spannableStringBuilder.setSpan(new ImageSpan(cj0Var, 0), 0, spannableStringBuilder.length(), 33);
        TextView textView3 = new TextView(context);
        this.f = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(aje.v0(null, i4, false));
        textView3.setGravity(5);
        textView3.setText(ki6.M0(2131748512, null));
        frameLayout.addView(textView3, nqh.e(-2, -2, 21));
        addView(frameLayout, nqh.d(-1, -2.0f, 55, 21.0f, 52.0f, 21.0f, 0.0f));
        this.n = new gf6(this, (byte) 0);
        a();
    }

    public final void a() {
        int i;
        boolean z;
        float f;
        float f2;
        int c = crh.c();
        li2 li2Var = this.e;
        li2Var.a();
        if (c <= 0) {
            li2Var.c(ki6.M0(2131748515, null), !ki6.a0, true);
        } else if (c >= 100) {
            li2Var.c(ki6.M0(2131748514, null), !ki6.a0, true);
        } else {
            float f3 = c;
            this.a.a(true, f3 / 100.0f);
            li2Var.c(nm.L2(ki6.M0(2131748506, null), TextUtils.concat(String.format("%d%% ", Integer.valueOf(Math.round(f3))), this.b), "%s"), !ki6.a0, true);
        }
        if (crh.f()) {
            i = 2131748512;
        } else {
            i = 2131748513;
        }
        String upperCase = ki6.M0(i, null).toUpperCase();
        li2 li2Var2 = this.c;
        li2Var2.setText(upperCase);
        if (c > 0 && c < 100) {
            z = true;
        } else {
            z = false;
        }
        float f4 = 0.0f;
        if (z != this.r) {
            this.r = z;
            li2Var2.clearAnimation();
            ViewPropertyAnimator animate = li2Var2.animate();
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            vs8.u(animate.alpha(f2), h63.h, 220L);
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
                public final if6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    byte b = r2;
                    if6 if6Var = this.b;
                    switch (b) {
                        case 0:
                            TextView textView = if6Var.f;
                            int v0 = aje.v0(null, aje.s6, false);
                            int v02 = aje.v0(null, aje.h6, false);
                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            if6Var.s = floatValue;
                            textView.setTextColor(ro2.f(floatValue, v0, v02));
                            return;
                        default:
                            TextView textView2 = if6Var.d;
                            int v03 = aje.v0(null, aje.s6, false);
                            int v04 = aje.v0(null, aje.h6, false);
                            float floatValue2 = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            if6Var.x = floatValue2;
                            textView2.setTextColor(ro2.f(floatValue2, v03, v04));
                            return;
                    }
                }
            });
            this.w.addListener(new hf6(this, f, (byte) 0));
            this.w.setInterpolator(h63.h);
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
                public final if6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                    byte b = r2;
                    if6 if6Var = this.b;
                    switch (b) {
                        case 0:
                            TextView textView = if6Var.f;
                            int v0 = aje.v0(null, aje.s6, false);
                            int v02 = aje.v0(null, aje.h6, false);
                            float floatValue = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            if6Var.s = floatValue;
                            textView.setTextColor(ro2.f(floatValue, v0, v02));
                            return;
                        default:
                            TextView textView2 = if6Var.d;
                            int v03 = aje.v0(null, aje.s6, false);
                            int v04 = aje.v0(null, aje.h6, false);
                            float floatValue2 = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            if6Var.x = floatValue2;
                            textView2.setTextColor(ro2.f(floatValue2, v03, v04));
                            return;
                    }
                }
            });
            this.y.addListener(new hf6(this, f4, (byte) 1));
            this.y.setInterpolator(h63.h);
            this.y.setDuration(320L);
            this.y.start();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.s6));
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
                    textView.setTextColor(ro2.f(this.s, aje.v0(null, aje.s6, false), aje.v0(null, aje.h6, false)));
                }
            } catch (Exception e) {
                tg4.g(e, true);
                return;
            }
        }
        TextView textView2 = this.d;
        if (textView2 != null && ((valueAnimator = this.y) == null || !valueAnimator.isRunning())) {
            textView2.setTextColor(ro2.f(this.x, aje.v0(null, aje.s6, false), aje.v0(null, aje.h6, false)));
        }
        li2 li2Var = this.c;
        if (li2Var != null) {
            li2Var.invalidate();
        }
    }
}
