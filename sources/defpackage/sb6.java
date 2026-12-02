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
public final class sb6 extends FrameLayout implements xsb {
    public final ub6 E;
    public final nh0 a;
    public final SpannableStringBuilder b;
    public final th2 c;
    public final TextView d;
    public final th2 e;
    public final TextView f;
    public final p3a h;
    public final qb6 n;
    public boolean r;
    public float s;
    public ValueAnimator w;
    public float x;
    public ValueAnimator y;

    public sb6(ub6 ub6Var, Context context) {
        super(context);
        int i;
        int i2;
        this.E = ub6Var;
        LinearLayout linearLayout = new LinearLayout(context);
        if (ue6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        linearLayout.setGravity(i);
        linearLayout.setImportantForAccessibility(4);
        TextView textView = new TextView(context);
        et2.s(textView, 1, 15.0f);
        int i3 = etb.L6;
        cub.X(textView, i3, null);
        if (ue6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2);
        textView.setText(ue6.N0("LiteBatteryTitle"));
        linearLayout.addView(textView, vxe.r(-2, -2, 16));
        th2 th2Var = new th2(context, true, false, false);
        th2Var.w = etb.b0(gl.M(4.0f), etb.p1(0.15f, etb.w0(null, i3, false)));
        this.c = th2Var;
        th2Var.setTypeface(gl.o());
        th2Var.setPadding(gl.M(5.33f), gl.M(2.0f), gl.M(5.33f), gl.M(2.0f));
        th2Var.setTextSize(gl.M(12.0f));
        cub.U(th2Var, i3, null);
        linearLayout.addView(th2Var, vxe.t(-2, 17, 16, 6, 1, 0, 0));
        addView(linearLayout, vxe.d(-1, -2.0f, 55, 21.0f, 17.0f, 21.0f, 0.0f));
        p3a p3aVar = new p3a(null, context, true);
        this.h = p3aVar;
        p3aVar.setReportChanges(true);
        p3aVar.setDelegate(new sq3(this));
        p3aVar.setProgress(mb6.c() / 100.0f);
        p3aVar.setImportantForAccessibility(2);
        addView(p3aVar, vxe.d(-1, 44.0f, 48, 6.0f, 68.0f, 6.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setImportantForAccessibility(4);
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        int i4 = etb.y6;
        textView2.setTextColor(etb.w0(null, i4, false));
        textView2.setGravity(3);
        textView2.setText(ue6.M0(2131748617, null));
        frameLayout.addView(textView2, vxe.e(-2, -2, 19));
        th2 th2Var2 = new th2(this, context);
        this.e = th2Var2;
        th2Var2.b(0.45f, 240L, q53.h);
        th2Var2.setGravity(1);
        th2Var2.setTextSize(gl.M(13.0f));
        cub.U(th2Var2, etb.n6, null);
        frameLayout.addView(th2Var2, vxe.e(-2, -2, 17));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("b");
        this.b = spannableStringBuilder;
        nh0 nh0Var = new nh0();
        this.a = nh0Var;
        nh0Var.a = th2Var2.getPaint();
        nh0Var.f = gl.M(1.5f);
        nh0Var.setBounds(gl.M(3.0f), gl.M(-20.0f), gl.M(23.0f), 0);
        spannableStringBuilder.setSpan(new ImageSpan(nh0Var, 0), 0, spannableStringBuilder.length(), 33);
        TextView textView3 = new TextView(context);
        this.f = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(etb.w0(null, i4, false));
        textView3.setGravity(5);
        textView3.setText(ue6.M0(2131748616, null));
        frameLayout.addView(textView3, vxe.e(-2, -2, 21));
        addView(frameLayout, vxe.d(-1, -2.0f, 55, 21.0f, 52.0f, 21.0f, 0.0f));
        this.n = new qb6(this, (byte) 0);
        a();
    }

    public final void a() {
        int i;
        boolean z;
        float f;
        float f2;
        int c = mb6.c();
        th2 th2Var = this.e;
        th2Var.a();
        if (c <= 0) {
            th2Var.c(ue6.M0(2131748619, null), !ue6.a0, true);
        } else if (c >= 100) {
            th2Var.c(ue6.M0(2131748618, null), !ue6.a0, true);
        } else {
            float f3 = c;
            this.a.a(true, f3 / 100.0f);
            th2Var.c(gl.H2(ue6.M0(2131748610, null), TextUtils.concat(String.format("%d%% ", Integer.valueOf(Math.round(f3))), this.b), "%s"), !ue6.a0, true);
        }
        if (mb6.f()) {
            i = 2131748616;
        } else {
            i = 2131748617;
        }
        String upperCase = ue6.M0(i, null).toUpperCase();
        th2 th2Var2 = this.c;
        th2Var2.setText(upperCase);
        if (c > 0 && c < 100) {
            z = true;
        } else {
            z = false;
        }
        float f4 = 0.0f;
        if (z != this.r) {
            this.r = z;
            th2Var2.clearAnimation();
            ViewPropertyAnimator animate = th2Var2.animate();
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            zo8.t(animate.alpha(f2), q53.h, 220L);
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
                public final sb6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    byte b = r2;
                    sb6 sb6Var = this.b;
                    switch (b) {
                        case 0:
                            TextView textView = sb6Var.f;
                            int w0 = etb.w0(null, etb.y6, false);
                            int w02 = etb.w0(null, etb.n6, false);
                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            sb6Var.s = floatValue;
                            textView.setTextColor(yn2.f(floatValue, w0, w02));
                            return;
                        default:
                            TextView textView2 = sb6Var.d;
                            int w03 = etb.w0(null, etb.y6, false);
                            int w04 = etb.w0(null, etb.n6, false);
                            float floatValue2 = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            sb6Var.x = floatValue2;
                            textView2.setTextColor(yn2.f(floatValue2, w03, w04));
                            return;
                    }
                }
            });
            this.w.addListener(new rb6(this, f, (byte) 0));
            this.w.setInterpolator(q53.h);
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
                public final sb6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                    byte b = r2;
                    sb6 sb6Var = this.b;
                    switch (b) {
                        case 0:
                            TextView textView = sb6Var.f;
                            int w0 = etb.w0(null, etb.y6, false);
                            int w02 = etb.w0(null, etb.n6, false);
                            float floatValue = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            sb6Var.s = floatValue;
                            textView.setTextColor(yn2.f(floatValue, w0, w02));
                            return;
                        default:
                            TextView textView2 = sb6Var.d;
                            int w03 = etb.w0(null, etb.y6, false);
                            int w04 = etb.w0(null, etb.n6, false);
                            float floatValue2 = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            sb6Var.x = floatValue2;
                            textView2.setTextColor(yn2.f(floatValue2, w03, w04));
                            return;
                    }
                }
            });
            this.y.addListener(new rb6(this, f4, (byte) 1));
            this.y.setInterpolator(q53.h);
            this.y.setDuration(320L);
            this.y.start();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.y6));
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.n.onInitializeAccessibilityNodeInfo(this, accessibilityNodeInfo);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(112.0f), 1073741824));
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
                    textView.setTextColor(yn2.f(this.s, etb.w0(null, etb.y6, false), etb.w0(null, etb.n6, false)));
                }
            } catch (Exception e) {
                zd4.g(e, true);
                return;
            }
        }
        TextView textView2 = this.d;
        if (textView2 != null && ((valueAnimator = this.y) == null || !valueAnimator.isRunning())) {
            textView2.setTextColor(yn2.f(this.x, etb.w0(null, etb.y6, false), etb.w0(null, etb.n6, false)));
        }
        th2 th2Var = this.c;
        if (th2Var != null) {
            th2Var.invalidate();
        }
    }
}
