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
public final class bu8 extends FrameLayout implements f38 {
    public final FrameLayout a;
    public final b6 b;
    public final p5b[] c;
    public final kp d;
    public AnimatorSet e;
    public AnimatorSet f;
    public boolean h;
    public ValueAnimator n;
    public float r;
    public int s;

    public bu8(Activity activity) {
        super(activity);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a = frameLayout;
        frameLayout.setPadding(cn.M(56.0f), 0, 0, 0);
        addView(frameLayout, mgf.e(-1, -1, 119));
        b6 b6Var = new b6(activity, (byte) 25);
        this.b = b6Var;
        b6Var.setPivotX(cn.M(16.0f));
        b6Var.setPadding(cn.M(16.0f), 0, 0, 0);
        b6Var.setClipToPadding(false);
        frameLayout.addView(b6Var, mgf.e(-1, -1, 119));
        this.c = new p5b[2];
        for (int i = 0; i < 2; i++) {
            this.c[i] = new p5b(activity);
            this.c[i].setGravity(19);
            this.c[i].setTextColor(-1);
            this.c[i].setTextSize(20);
            this.c[i].setTypeface(cn.o());
            this.c[i].setDrawablePadding(cn.M(4.0f));
            this.c[i].setScrollNonFitText(true);
            this.b.addView(this.c[i], mgf.e(-1, -2, 19));
        }
        kp kpVar = new kp(activity, true, false, false);
        this.d = kpVar;
        kpVar.b(0.4f, 320L, m93.h);
        kpVar.setTextSize(cn.M(14.0f));
        kpVar.setGravity(19);
        kpVar.setTextColor(-1);
        kpVar.setEllipsizeByGradient(true);
        kpVar.setImportantForAccessibility(1);
        kpVar.setAccessibilityLiveRegion(1);
        this.a.addView(kpVar, mgf.d(-1, 20.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f));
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
        kp kpVar = this.d;
        if (z3 != z4) {
            this.h = z3;
            AnimatorSet animatorSet = this.f;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            Point point = cn.q;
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
            int M = cn.M(i - i2);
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
                arrayList.add(ObjectAnimator.ofFloat(kpVar, View.ALPHA, f3));
                float[] fArr = {M};
                Property property = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(kpVar, property, fArr));
                if (!isEmpty) {
                    f6 = cn.M(-12.0f);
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
                this.f.setInterpolator(m93.h);
                this.f.start();
            } else {
                if (!isEmpty) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                kpVar.setAlpha(f);
                kpVar.setTranslationY(M);
                if (!isEmpty) {
                    f6 = cn.M(-12.0f);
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
        kpVar.c(charSequence, z, true);
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = null;
        }
        kpVar.setContentDescription(charSequence);
    }

    public final void b(boolean z) {
        int i;
        int i2;
        p5b[] p5bVarArr = this.c;
        int i3 = 0;
        TextPaint paint = p5bVarArr[0].getPaint();
        float O = cn.O(0.66f);
        if (z) {
            i = 1912602624;
        } else {
            i = 0;
        }
        paint.setShadowLayer(O, 0.0f, 1.0f, i);
        TextPaint paint2 = p5bVarArr[1].getPaint();
        float O2 = cn.O(0.66f);
        if (z) {
            i2 = 1912602624;
        } else {
            i2 = 0;
        }
        paint2.setShadowLayer(O2, 0.0f, 1.0f, i2);
        jp drawable = this.d.getDrawable();
        float O3 = cn.O(0.66f);
        if (z) {
            i3 = 1912602624;
        }
        drawable.s(O3, 1.0f, i3);
    }

    public final void c(CharSequence charSequence) {
        boolean equals;
        p5b[] p5bVarArr = this.c;
        p5bVarArr[1].setAlpha(0.0f);
        p5bVarArr[1].setVisibility(8);
        CharSequence text = p5bVarArr[0].getText();
        if (text == null) {
            equals = false;
        } else {
            equals = TextUtils.equals(text.toString(), charSequence.toString());
        }
        if (!equals) {
            p5b p5bVar = p5bVarArr[0];
            p5bVar.V = 0.0f;
            p5bVar.b();
        }
        p5bVarArr[0].k(charSequence);
        p5bVarArr[0].setAlpha(1.0f);
        p5bVarArr[0].setTranslationX(0.0f);
        p5bVarArr[0].setTranslationY(0.0f);
    }

    public final void d(CharSequence charSequence, boolean z, boolean z2) {
        boolean equals;
        int i;
        Property property;
        p5b[] p5bVarArr = this.c;
        CharSequence text = p5bVarArr[0].getText();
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
        p5b p5bVar = p5bVarArr[1];
        p5b p5bVar2 = p5bVarArr[0];
        p5bVar.getClass();
        p5bVar.V = p5bVar2.V;
        p5bVar.b();
        p5bVarArr[1].k(p5bVarArr[0].getText());
        p5bVarArr[1].setRightPadding((int) this.r);
        p5b p5bVar3 = p5bVarArr[0];
        p5bVar3.V = 0.0f;
        p5bVar3.b();
        p5bVarArr[0].k(charSequence);
        int M = cn.M(8.0f);
        if (z2) {
            i = 1;
        } else {
            i = -1;
        }
        float f = M * i;
        p5bVarArr[1].setTranslationX(0.0f);
        p5bVarArr[1].setTranslationY(0.0f);
        if (z) {
            p5bVarArr[0].setTranslationX(0.0f);
            p5bVarArr[0].setTranslationY(-f);
        } else {
            p5bVarArr[0].setTranslationX(-f);
            p5bVarArr[0].setTranslationY(0.0f);
        }
        p5bVarArr[0].setAlpha(0.0f);
        p5bVarArr[1].setAlpha(1.0f);
        p5bVarArr[0].setVisibility(0);
        p5bVarArr[1].setVisibility(0);
        ArrayList arrayList = new ArrayList();
        Property property2 = View.ALPHA;
        arrayList.add(ObjectAnimator.ofFloat(p5bVarArr[1], property2, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(p5bVarArr[0], property2, 1.0f));
        p5b p5bVar4 = p5bVarArr[1];
        Property property3 = View.TRANSLATION_X;
        Property property4 = View.TRANSLATION_Y;
        if (z) {
            property = property4;
        } else {
            property = property3;
        }
        arrayList.add(ObjectAnimator.ofFloat(p5bVar4, property, f));
        p5b p5bVar5 = p5bVarArr[0];
        if (z) {
            property3 = property4;
        }
        arrayList.add(ObjectAnimator.ofFloat(p5bVar5, property3, 0.0f));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.e = animatorSet2;
        animatorSet2.playTogether(arrayList);
        this.e.addListener(new o58(this, (byte) 22));
        this.e.setDuration(320L);
        this.e.setInterpolator(m93.h);
        this.e.start();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.r4) {
            p5b[] p5bVarArr = this.c;
            p5bVarArr[0].invalidate();
            p5bVarArr[1].invalidate();
            this.d.invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        j38.e().b(this, j38.r4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j38.e().n(this, j38.r4);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.a.layout(0, cn.m, i3 - i, i4 - i2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = cn.m;
        int i4 = this.s;
        int i5 = cn.q.y;
        if (i4 != i5) {
            this.s = i5;
            this.h = !this.h;
            a(this.d.getText(), false);
        }
        this.a.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2 - i3, 1073741824));
        setMeasuredDimension(size, size2);
    }
}
