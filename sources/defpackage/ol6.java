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
public final class ol6 extends FrameLayout implements hrd {
    public final ql6 H;
    public final vj0 a;
    public final SpannableStringBuilder b;
    public final yk2 c;
    public final TextView d;
    public final yk2 e;
    public final TextView f;
    public final vga h;
    public final ml6 n;
    public boolean r;
    public float s;
    public ValueAnimator w;
    public float x;
    public ValueAnimator y;

    public ol6(ql6 ql6Var, Context context) {
        super(context);
        int i;
        int i2;
        this.H = ql6Var;
        LinearLayout linearLayout = new LinearLayout(context);
        if (qo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        linearLayout.setGravity(i);
        linearLayout.setImportantForAccessibility(4);
        TextView textView = new TextView(context);
        sw2.t(textView, 1, 15.0f);
        int i3 = ord.F6;
        qsd.X(textView, i3, null);
        if (qo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2);
        textView.setText(qo6.N0("LiteBatteryTitle"));
        linearLayout.addView(textView, tzg.r(-2, -2, 16));
        yk2 yk2Var = new yk2(context, true, false, false);
        yk2Var.w = ord.Z(an.M(4.0f), ord.q1(0.15f, ord.v0(null, i3, false)));
        this.c = yk2Var;
        yk2Var.setTypeface(an.o());
        yk2Var.setPadding(an.M(5.33f), an.M(2.0f), an.M(5.33f), an.M(2.0f));
        yk2Var.setTextSize(an.M(12.0f));
        qsd.U(yk2Var, i3, null);
        linearLayout.addView(yk2Var, tzg.t(-2, 17, 16, 6, 1, 0, 0));
        addView(linearLayout, tzg.d(-1, -2.0f, 55, 21.0f, 17.0f, 21.0f, 0.0f));
        vga vgaVar = new vga(null, context, true);
        this.h = vgaVar;
        vgaVar.setReportChanges(true);
        vgaVar.setDelegate(new bl3(this, (byte) 16));
        vgaVar.setProgress(il6.c() / 100.0f);
        vgaVar.setImportantForAccessibility(2);
        addView(vgaVar, tzg.d(-1, 44.0f, 48, 6.0f, 68.0f, 6.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setImportantForAccessibility(4);
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        int i4 = ord.s6;
        textView2.setTextColor(ord.v0(null, i4, false));
        textView2.setGravity(3);
        textView2.setText(qo6.M0(2131748513, null));
        frameLayout.addView(textView2, tzg.e(-2, -2, 19));
        yk2 yk2Var2 = new yk2(this, context);
        this.e = yk2Var2;
        yk2Var2.b(0.45f, 240L, d93.h);
        yk2Var2.setGravity(1);
        yk2Var2.setTextSize(an.M(13.0f));
        qsd.U(yk2Var2, ord.h6, null);
        frameLayout.addView(yk2Var2, tzg.e(-2, -2, 17));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("b");
        this.b = spannableStringBuilder;
        vj0 vj0Var = new vj0();
        this.a = vj0Var;
        vj0Var.a = yk2Var2.getPaint();
        vj0Var.f = an.M(1.5f);
        vj0Var.setBounds(an.M(3.0f), an.M(-20.0f), an.M(23.0f), 0);
        spannableStringBuilder.setSpan(new ImageSpan(vj0Var, 0), 0, spannableStringBuilder.length(), 33);
        TextView textView3 = new TextView(context);
        this.f = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(ord.v0(null, i4, false));
        textView3.setGravity(5);
        textView3.setText(qo6.M0(2131748512, null));
        frameLayout.addView(textView3, tzg.e(-2, -2, 21));
        addView(frameLayout, tzg.d(-1, -2.0f, 55, 21.0f, 52.0f, 21.0f, 0.0f));
        this.n = new ml6(this, (byte) 0);
        a();
    }

    public final void a() {
        int i;
        boolean z;
        float f;
        float f2;
        int c = il6.c();
        yk2 yk2Var = this.e;
        yk2Var.a();
        if (c <= 0) {
            yk2Var.c(qo6.M0(2131748515, null), !qo6.a0, true);
        } else if (c >= 100) {
            yk2Var.c(qo6.M0(2131748514, null), !qo6.a0, true);
        } else {
            float f3 = c;
            this.a.a(true, f3 / 100.0f);
            yk2Var.c(an.L2(qo6.M0(2131748506, null), TextUtils.concat(String.format("%d%% ", Integer.valueOf(Math.round(f3))), this.b), "%s"), !qo6.a0, true);
        }
        if (il6.f()) {
            i = 2131748512;
        } else {
            i = 2131748513;
        }
        String upperCase = qo6.M0(i, null).toUpperCase();
        yk2 yk2Var2 = this.c;
        yk2Var2.setText(upperCase);
        if (c > 0 && c < 100) {
            z = true;
        } else {
            z = false;
        }
        float f4 = 0.0f;
        if (z != this.r) {
            this.r = z;
            yk2Var2.clearAnimation();
            ViewPropertyAnimator animate = yk2Var2.animate();
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            g19.u(animate.alpha(f2), d93.h, 220L);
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
                public final ol6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    byte b = r2;
                    ol6 ol6Var = this.b;
                    switch (b) {
                        case 0:
                            TextView textView = ol6Var.f;
                            int v0 = ord.v0(null, ord.s6, false);
                            int v02 = ord.v0(null, ord.h6, false);
                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            ol6Var.s = floatValue;
                            textView.setTextColor(gr2.f(floatValue, v0, v02));
                            return;
                        default:
                            TextView textView2 = ol6Var.d;
                            int v03 = ord.v0(null, ord.s6, false);
                            int v04 = ord.v0(null, ord.h6, false);
                            float floatValue2 = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            ol6Var.x = floatValue2;
                            textView2.setTextColor(gr2.f(floatValue2, v03, v04));
                            return;
                    }
                }
            });
            this.w.addListener(new nl6(this, f, (byte) 0));
            this.w.setInterpolator(d93.h);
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
                public final ol6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                    byte b = r2;
                    ol6 ol6Var = this.b;
                    switch (b) {
                        case 0:
                            TextView textView = ol6Var.f;
                            int v0 = ord.v0(null, ord.s6, false);
                            int v02 = ord.v0(null, ord.h6, false);
                            float floatValue = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            ol6Var.s = floatValue;
                            textView.setTextColor(gr2.f(floatValue, v0, v02));
                            return;
                        default:
                            TextView textView2 = ol6Var.d;
                            int v03 = ord.v0(null, ord.s6, false);
                            int v04 = ord.v0(null, ord.h6, false);
                            float floatValue2 = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            ol6Var.x = floatValue2;
                            textView2.setTextColor(gr2.f(floatValue2, v03, v04));
                            return;
                    }
                }
            });
            this.y.addListener(new nl6(this, f4, (byte) 1));
            this.y.setInterpolator(d93.h);
            this.y.setDuration(320L);
            this.y.start();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.s6));
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.n.onInitializeAccessibilityNodeInfo(this, accessibilityNodeInfo);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(112.0f), 1073741824));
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
                    textView.setTextColor(gr2.f(this.s, ord.v0(null, ord.s6, false), ord.v0(null, ord.h6, false)));
                }
            } catch (Exception e) {
                mk4.g(e, true);
                return;
            }
        }
        TextView textView2 = this.d;
        if (textView2 != null && ((valueAnimator = this.y) == null || !valueAnimator.isRunning())) {
            textView2.setTextColor(gr2.f(this.x, ord.v0(null, ord.s6, false), ord.v0(null, ord.h6, false)));
        }
        yk2 yk2Var = this.c;
        if (yk2Var != null) {
            yk2Var.invalidate();
        }
    }
}
