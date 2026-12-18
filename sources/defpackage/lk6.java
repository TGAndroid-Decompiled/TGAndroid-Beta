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
public final class lk6 extends FrameLayout implements c6c {
    public final nk6 H;
    public final yi0 a;
    public final SpannableStringBuilder b;
    public final ek2 c;
    public final TextView d;
    public final ek2 e;
    public final TextView f;
    public final nfa h;
    public final jk6 n;
    public boolean r;
    public float s;
    public ValueAnimator w;
    public float x;
    public ValueAnimator y;

    public lk6(nk6 nk6Var, Context context) {
        super(context);
        int i;
        int i2;
        this.H = nk6Var;
        LinearLayout linearLayout = new LinearLayout(context);
        if (on6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        linearLayout.setGravity(i);
        linearLayout.setImportantForAccessibility(4);
        TextView textView = new TextView(context);
        xv2.t(textView, 1, 15.0f);
        int i3 = j6c.F6;
        m7c.X(textView, i3, null);
        if (on6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2);
        textView.setText(on6.N0("LiteBatteryTitle"));
        linearLayout.addView(textView, zdf.r(-2, -2, 16));
        ek2 ek2Var = new ek2(context, true, false, false);
        ek2Var.w = j6c.Y(cm.M(4.0f), j6c.p1(0.15f, j6c.v0(null, i3, false)));
        this.c = ek2Var;
        ek2Var.setTypeface(cm.o());
        ek2Var.setPadding(cm.M(5.33f), cm.M(2.0f), cm.M(5.33f), cm.M(2.0f));
        ek2Var.setTextSize(cm.M(12.0f));
        m7c.U(ek2Var, i3, null);
        linearLayout.addView(ek2Var, zdf.t(-2, 17, 16, 6, 1, 0, 0));
        addView(linearLayout, zdf.d(-1, -2.0f, 55, 21.0f, 17.0f, 21.0f, 0.0f));
        nfa nfaVar = new nfa(null, context, true);
        this.h = nfaVar;
        nfaVar.setReportChanges(true);
        nfaVar.setDelegate(new ah3(this));
        nfaVar.setProgress(fk6.c() / 100.0f);
        nfaVar.setImportantForAccessibility(2);
        addView(nfaVar, zdf.d(-1, 44.0f, 48, 6.0f, 68.0f, 6.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setImportantForAccessibility(4);
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        int i4 = j6c.s6;
        textView2.setTextColor(j6c.v0(null, i4, false));
        textView2.setGravity(3);
        textView2.setText(on6.M0(2131748556, null));
        frameLayout.addView(textView2, zdf.e(-2, -2, 19));
        ek2 ek2Var2 = new ek2(this, context);
        this.e = ek2Var2;
        ek2Var2.b(0.45f, 240L, i83.h);
        ek2Var2.setGravity(1);
        ek2Var2.setTextSize(cm.M(13.0f));
        m7c.U(ek2Var2, j6c.h6, null);
        frameLayout.addView(ek2Var2, zdf.e(-2, -2, 17));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("b");
        this.b = spannableStringBuilder;
        yi0 yi0Var = new yi0();
        this.a = yi0Var;
        yi0Var.a = ek2Var2.getPaint();
        yi0Var.f = cm.M(1.5f);
        yi0Var.setBounds(cm.M(3.0f), cm.M(-20.0f), cm.M(23.0f), 0);
        spannableStringBuilder.setSpan(new ImageSpan(yi0Var, 0), 0, spannableStringBuilder.length(), 33);
        TextView textView3 = new TextView(context);
        this.f = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(j6c.v0(null, i4, false));
        textView3.setGravity(5);
        textView3.setText(on6.M0(2131748555, null));
        frameLayout.addView(textView3, zdf.e(-2, -2, 21));
        addView(frameLayout, zdf.d(-1, -2.0f, 55, 21.0f, 52.0f, 21.0f, 0.0f));
        this.n = new jk6(this, (byte) 0);
        a();
    }

    public final void a() {
        int i;
        boolean z;
        float f;
        float f2;
        int c = fk6.c();
        ek2 ek2Var = this.e;
        ek2Var.a();
        if (c <= 0) {
            ek2Var.c(on6.M0(2131748558, null), !on6.a0, true);
        } else if (c >= 100) {
            ek2Var.c(on6.M0(2131748557, null), !on6.a0, true);
        } else {
            float f3 = c;
            this.a.a(true, f3 / 100.0f);
            ek2Var.c(cm.J2(on6.M0(2131748549, null), TextUtils.concat(String.format("%d%% ", Integer.valueOf(Math.round(f3))), this.b), "%s"), !on6.a0, true);
        }
        if (fk6.f()) {
            i = 2131748555;
        } else {
            i = 2131748556;
        }
        String upperCase = on6.M0(i, null).toUpperCase();
        ek2 ek2Var2 = this.c;
        ek2Var2.setText(upperCase);
        if (c > 0 && c < 100) {
            z = true;
        } else {
            z = false;
        }
        float f4 = 0.0f;
        if (z != this.r) {
            this.r = z;
            ek2Var2.clearAnimation();
            ViewPropertyAnimator animate = ek2Var2.animate();
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            wz8.u(animate.alpha(f2), i83.h, 220L);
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
                public final lk6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    byte b = r2;
                    lk6 lk6Var = this.b;
                    switch (b) {
                        case 0:
                            TextView textView = lk6Var.f;
                            int v0 = j6c.v0(null, j6c.s6, false);
                            int v02 = j6c.v0(null, j6c.h6, false);
                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            lk6Var.s = floatValue;
                            textView.setTextColor(lq2.f(floatValue, v0, v02));
                            return;
                        default:
                            TextView textView2 = lk6Var.d;
                            int v03 = j6c.v0(null, j6c.s6, false);
                            int v04 = j6c.v0(null, j6c.h6, false);
                            float floatValue2 = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            lk6Var.x = floatValue2;
                            textView2.setTextColor(lq2.f(floatValue2, v03, v04));
                            return;
                    }
                }
            });
            this.w.addListener(new kk6(this, f, (byte) 0));
            this.w.setInterpolator(i83.h);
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
                public final lk6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                    byte b = r2;
                    lk6 lk6Var = this.b;
                    switch (b) {
                        case 0:
                            TextView textView = lk6Var.f;
                            int v0 = j6c.v0(null, j6c.s6, false);
                            int v02 = j6c.v0(null, j6c.h6, false);
                            float floatValue = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            lk6Var.s = floatValue;
                            textView.setTextColor(lq2.f(floatValue, v0, v02));
                            return;
                        default:
                            TextView textView2 = lk6Var.d;
                            int v03 = j6c.v0(null, j6c.s6, false);
                            int v04 = j6c.v0(null, j6c.h6, false);
                            float floatValue2 = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            lk6Var.x = floatValue2;
                            textView2.setTextColor(lq2.f(floatValue2, v03, v04));
                            return;
                    }
                }
            });
            this.y.addListener(new kk6(this, f4, (byte) 1));
            this.y.setInterpolator(i83.h);
            this.y.setDuration(320L);
            this.y.start();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.s6));
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.n.onInitializeAccessibilityNodeInfo(this, accessibilityNodeInfo);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(112.0f), 1073741824));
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
                    textView.setTextColor(lq2.f(this.s, j6c.v0(null, j6c.s6, false), j6c.v0(null, j6c.h6, false)));
                }
            } catch (Exception e) {
                pj4.g(e, true);
                return;
            }
        }
        TextView textView2 = this.d;
        if (textView2 != null && ((valueAnimator = this.y) == null || !valueAnimator.isRunning())) {
            textView2.setTextColor(lq2.f(this.x, j6c.v0(null, j6c.s6, false), j6c.v0(null, j6c.h6, false)));
        }
        ek2 ek2Var = this.c;
        if (ek2Var != null) {
            ek2Var.invalidate();
        }
    }
}
