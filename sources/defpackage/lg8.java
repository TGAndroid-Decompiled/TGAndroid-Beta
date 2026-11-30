package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Point;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class lg8 extends FrameLayout implements hq7 {
    public final FrameLayout a;
    public final b6 b;
    public final xpa[] c;
    public final in d;
    public AnimatorSet e;
    public AnimatorSet f;
    public boolean h;
    public ValueAnimator n;
    public float r;
    public int s;

    public lg8(Activity activity) {
        super(activity);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a = frameLayout;
        frameLayout.setPadding(hl.M(56.0f), 0, 0, 0);
        addView(frameLayout, rwe.e(-1, -1, 119));
        b6 b6Var = new b6(activity, (byte) 25);
        this.b = b6Var;
        b6Var.setPivotX(hl.M(16.0f));
        b6Var.setPadding(hl.M(16.0f), 0, 0, 0);
        b6Var.setClipToPadding(false);
        frameLayout.addView(b6Var, rwe.e(-1, -1, 119));
        this.c = new xpa[2];
        for (int i = 0; i < 2; i++) {
            this.c[i] = new xpa(activity);
            this.c[i].setGravity(19);
            this.c[i].setTextColor(-1);
            this.c[i].setTextSize(20);
            this.c[i].setTypeface(hl.o());
            this.c[i].setDrawablePadding(hl.M(4.0f));
            this.c[i].setScrollNonFitText(true);
            this.b.addView(this.c[i], rwe.e(-1, -2, 19));
        }
        in inVar = new in(activity, true, false, false);
        this.d = inVar;
        inVar.b(0.4f, 320L, v43.h);
        inVar.setTextSize(hl.M(14.0f));
        inVar.setGravity(19);
        inVar.setTextColor(-1);
        inVar.setEllipsizeByGradient(true);
        inVar.setImportantForAccessibility(1);
        inVar.setAccessibilityLiveRegion(1);
        this.a.addView(inVar, rwe.d(-1, 20.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a(CharSequence charSequence, boolean z) {
        boolean z2;
        int i;
        int i2;
        float f;
        float f2;
        float f3;
        float f4;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z3 = !isEmpty;
        boolean z4 = this.h;
        in inVar = this.d;
        if (z3 != z4) {
            this.h = z3;
            AnimatorSet animatorSet = this.f;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            Point point = hl.q;
            if (point.x > point.y) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!isEmpty) {
                i = 30;
            } else {
                i = 33;
            }
            if (z2) {
                i2 = 6;
            } else {
                i2 = 0;
            }
            int M = hl.M(i - i2);
            float f5 = 0.87f;
            float f6 = 0.0f;
            b6 b6Var = this.b;
            if (z) {
                ArrayList arrayList = new ArrayList();
                if (!isEmpty) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(inVar, View.ALPHA, f3));
                float[] fArr = {M};
                Property property = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(inVar, property, fArr));
                if (!isEmpty) {
                    f6 = hl.M(-12.0f);
                }
                arrayList.add(ObjectAnimator.ofFloat(b6Var, property, f6));
                if (!isEmpty) {
                    f4 = 0.87f;
                } else {
                    f4 = 1.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(b6Var, View.SCALE_X, f4));
                if (isEmpty) {
                    f5 = 1.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(b6Var, View.SCALE_Y, f5));
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(arrayList);
                this.f.setInterpolator(v43.h);
                this.f.start();
            } else {
                if (!isEmpty) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                inVar.setAlpha(f);
                inVar.setTranslationY(M);
                if (!isEmpty) {
                    f6 = hl.M(-12.0f);
                }
                b6Var.setTranslationY(f6);
                if (!isEmpty) {
                    f2 = 0.87f;
                } else {
                    f2 = 1.0f;
                }
                b6Var.setScaleX(f2);
                if (isEmpty) {
                    f5 = 1.0f;
                }
                b6Var.setScaleY(f5);
            }
        }
        inVar.c(charSequence, z, true);
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = null;
        }
        inVar.setContentDescription(charSequence);
    }

    public final void b(boolean z) {
        int i;
        int i2;
        xpa[] xpaVarArr = this.c;
        int i3 = 0;
        TextPaint paint = xpaVarArr[0].getPaint();
        float O = hl.O(0.66f);
        if (z) {
            i = 1912602624;
        } else {
            i = 0;
        }
        paint.setShadowLayer(O, 0.0f, 1.0f, i);
        TextPaint paint2 = xpaVarArr[1].getPaint();
        float O2 = hl.O(0.66f);
        if (z) {
            i2 = 1912602624;
        } else {
            i2 = 0;
        }
        paint2.setShadowLayer(O2, 0.0f, 1.0f, i2);
        hn drawable = this.d.getDrawable();
        float O3 = hl.O(0.66f);
        if (z) {
            i3 = 1912602624;
        }
        drawable.s(O3, 1.0f, i3);
    }

    public final void c(CharSequence charSequence) {
        boolean equals;
        xpa[] xpaVarArr = this.c;
        xpaVarArr[1].setAlpha(0.0f);
        xpaVarArr[1].setVisibility(8);
        CharSequence text = xpaVarArr[0].getText();
        if (text == null) {
            equals = false;
        } else {
            equals = TextUtils.equals(text.toString(), charSequence.toString());
        }
        if (!equals) {
            xpa xpaVar = xpaVarArr[0];
            xpaVar.S = 0.0f;
            xpaVar.b();
        }
        xpaVarArr[0].k(charSequence);
        xpaVarArr[0].setAlpha(1.0f);
        xpaVarArr[0].setTranslationX(0.0f);
        xpaVarArr[0].setTranslationY(0.0f);
    }

    public final void d(CharSequence charSequence, boolean z, boolean z2) {
        boolean equals;
        int i;
        Property property;
        xpa[] xpaVarArr = this.c;
        CharSequence text = xpaVarArr[0].getText();
        if (text == null) {
            equals = false;
        } else {
            equals = TextUtils.equals(text.toString(), charSequence.toString());
        }
        if (equals) {
            return;
        }
        AnimatorSet animatorSet = this.e;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.e = null;
        }
        xpa xpaVar = xpaVarArr[1];
        xpa xpaVar2 = xpaVarArr[0];
        xpaVar.getClass();
        xpaVar.S = xpaVar2.S;
        xpaVar.b();
        xpaVarArr[1].k(xpaVarArr[0].getText());
        xpaVarArr[1].setRightPadding((int) this.r);
        xpa xpaVar3 = xpaVarArr[0];
        xpaVar3.S = 0.0f;
        xpaVar3.b();
        xpaVarArr[0].k(charSequence);
        int M = hl.M(8.0f);
        if (z2) {
            i = 1;
        } else {
            i = -1;
        }
        float f = M * i;
        xpaVarArr[1].setTranslationX(0.0f);
        xpaVarArr[1].setTranslationY(0.0f);
        if (z) {
            xpaVarArr[0].setTranslationX(0.0f);
            xpaVarArr[0].setTranslationY(-f);
        } else {
            xpaVarArr[0].setTranslationX(-f);
            xpaVarArr[0].setTranslationY(0.0f);
        }
        xpaVarArr[0].setAlpha(0.0f);
        xpaVarArr[1].setAlpha(1.0f);
        xpaVarArr[0].setVisibility(0);
        xpaVarArr[1].setVisibility(0);
        ArrayList arrayList = new ArrayList();
        Property property2 = View.ALPHA;
        arrayList.add(ObjectAnimator.ofFloat(xpaVarArr[1], property2, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(xpaVarArr[0], property2, 1.0f));
        xpa xpaVar4 = xpaVarArr[1];
        Property property3 = View.TRANSLATION_X;
        Property property4 = View.TRANSLATION_Y;
        if (z) {
            property = property4;
        } else {
            property = property3;
        }
        arrayList.add(ObjectAnimator.ofFloat(xpaVar4, property, f));
        xpa xpaVar5 = xpaVarArr[0];
        if (z) {
            property3 = property4;
        }
        arrayList.add(ObjectAnimator.ofFloat(xpaVar5, property3, 0.0f));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.e = animatorSet2;
        animatorSet2.playTogether(arrayList);
        this.e.addListener(new sb8(this, (byte) 11));
        this.e.setDuration(320L);
        this.e.setInterpolator(v43.h);
        this.e.start();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.l4) {
            xpa[] xpaVarArr = this.c;
            xpaVarArr[0].invalidate();
            xpaVarArr[1].invalidate();
            this.d.invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lq7.e().b(this, lq7.l4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lq7.e().n(this, lq7.l4);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.a.layout(0, hl.m, i3 - i, i4 - i2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = hl.m;
        int i4 = this.s;
        int i5 = hl.q.y;
        if (i4 != i5) {
            this.s = i5;
            this.h = !this.h;
            a(this.d.getText(), false);
        }
        this.a.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2 - i3, 1073741824));
        setMeasuredDimension(size, size2);
    }
}
