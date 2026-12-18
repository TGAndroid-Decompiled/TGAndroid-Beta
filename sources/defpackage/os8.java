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
public final class os8 extends FrameLayout implements r18 {
    public final FrameLayout a;
    public final b6 b;
    public final t3b[] c;
    public final ko d;
    public AnimatorSet e;
    public AnimatorSet f;
    public boolean h;
    public ValueAnimator n;
    public float r;
    public int s;

    public os8(Activity activity) {
        super(activity);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a = frameLayout;
        frameLayout.setPadding(cm.M(56.0f), 0, 0, 0);
        addView(frameLayout, zdf.e(-1, -1, 119));
        b6 b6Var = new b6(activity, (byte) 25);
        this.b = b6Var;
        b6Var.setPivotX(cm.M(16.0f));
        b6Var.setPadding(cm.M(16.0f), 0, 0, 0);
        b6Var.setClipToPadding(false);
        frameLayout.addView(b6Var, zdf.e(-1, -1, 119));
        this.c = new t3b[2];
        for (int i = 0; i < 2; i++) {
            this.c[i] = new t3b(activity);
            this.c[i].setGravity(19);
            this.c[i].setTextColor(-1);
            this.c[i].setTextSize(20);
            this.c[i].setTypeface(cm.o());
            this.c[i].setDrawablePadding(cm.M(4.0f));
            this.c[i].setScrollNonFitText(true);
            this.b.addView(this.c[i], zdf.e(-1, -2, 19));
        }
        ko koVar = new ko(activity, true, false, false);
        this.d = koVar;
        koVar.b(0.4f, 320L, i83.h);
        koVar.setTextSize(cm.M(14.0f));
        koVar.setGravity(19);
        koVar.setTextColor(-1);
        koVar.setEllipsizeByGradient(true);
        koVar.setImportantForAccessibility(1);
        koVar.setAccessibilityLiveRegion(1);
        this.a.addView(koVar, zdf.d(-1, 20.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f));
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
        ko koVar = this.d;
        if (z3 != z4) {
            this.h = z3;
            AnimatorSet animatorSet = this.f;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            Point point = cm.q;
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
            int M = cm.M(i - i2);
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
                arrayList.add(ObjectAnimator.ofFloat(koVar, View.ALPHA, f3));
                float[] fArr = {M};
                Property property = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(koVar, property, fArr));
                if (!isEmpty) {
                    f6 = cm.M(-12.0f);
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
                this.f.setInterpolator(i83.h);
                this.f.start();
            } else {
                if (!isEmpty) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                koVar.setAlpha(f);
                koVar.setTranslationY(M);
                if (!isEmpty) {
                    f6 = cm.M(-12.0f);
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
        koVar.c(charSequence, z, true);
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = null;
        }
        koVar.setContentDescription(charSequence);
    }

    public final void b(boolean z) {
        int i;
        int i2;
        t3b[] t3bVarArr = this.c;
        int i3 = 0;
        TextPaint paint = t3bVarArr[0].getPaint();
        float O = cm.O(0.66f);
        if (z) {
            i = 1912602624;
        } else {
            i = 0;
        }
        paint.setShadowLayer(O, 0.0f, 1.0f, i);
        TextPaint paint2 = t3bVarArr[1].getPaint();
        float O2 = cm.O(0.66f);
        if (z) {
            i2 = 1912602624;
        } else {
            i2 = 0;
        }
        paint2.setShadowLayer(O2, 0.0f, 1.0f, i2);
        jo drawable = this.d.getDrawable();
        float O3 = cm.O(0.66f);
        if (z) {
            i3 = 1912602624;
        }
        drawable.s(O3, 1.0f, i3);
    }

    public final void c(CharSequence charSequence) {
        boolean equals;
        t3b[] t3bVarArr = this.c;
        t3bVarArr[1].setAlpha(0.0f);
        t3bVarArr[1].setVisibility(8);
        CharSequence text = t3bVarArr[0].getText();
        if (text == null) {
            equals = false;
        } else {
            equals = TextUtils.equals(text.toString(), charSequence.toString());
        }
        if (!equals) {
            t3b t3bVar = t3bVarArr[0];
            t3bVar.V = 0.0f;
            t3bVar.b();
        }
        t3bVarArr[0].k(charSequence);
        t3bVarArr[0].setAlpha(1.0f);
        t3bVarArr[0].setTranslationX(0.0f);
        t3bVarArr[0].setTranslationY(0.0f);
    }

    public final void d(CharSequence charSequence, boolean z, boolean z2) {
        boolean equals;
        int i;
        Property property;
        t3b[] t3bVarArr = this.c;
        CharSequence text = t3bVarArr[0].getText();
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
        t3b t3bVar = t3bVarArr[1];
        t3b t3bVar2 = t3bVarArr[0];
        t3bVar.getClass();
        t3bVar.V = t3bVar2.V;
        t3bVar.b();
        t3bVarArr[1].k(t3bVarArr[0].getText());
        t3bVarArr[1].setRightPadding((int) this.r);
        t3b t3bVar3 = t3bVarArr[0];
        t3bVar3.V = 0.0f;
        t3bVar3.b();
        t3bVarArr[0].k(charSequence);
        int M = cm.M(8.0f);
        if (z2) {
            i = 1;
        } else {
            i = -1;
        }
        float f = M * i;
        t3bVarArr[1].setTranslationX(0.0f);
        t3bVarArr[1].setTranslationY(0.0f);
        if (z) {
            t3bVarArr[0].setTranslationX(0.0f);
            t3bVarArr[0].setTranslationY(-f);
        } else {
            t3bVarArr[0].setTranslationX(-f);
            t3bVarArr[0].setTranslationY(0.0f);
        }
        t3bVarArr[0].setAlpha(0.0f);
        t3bVarArr[1].setAlpha(1.0f);
        t3bVarArr[0].setVisibility(0);
        t3bVarArr[1].setVisibility(0);
        ArrayList arrayList = new ArrayList();
        Property property2 = View.ALPHA;
        arrayList.add(ObjectAnimator.ofFloat(t3bVarArr[1], property2, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(t3bVarArr[0], property2, 1.0f));
        t3b t3bVar4 = t3bVarArr[1];
        Property property3 = View.TRANSLATION_X;
        Property property4 = View.TRANSLATION_Y;
        if (z) {
            property = property4;
        } else {
            property = property3;
        }
        arrayList.add(ObjectAnimator.ofFloat(t3bVar4, property, f));
        t3b t3bVar5 = t3bVarArr[0];
        if (z) {
            property3 = property4;
        }
        arrayList.add(ObjectAnimator.ofFloat(t3bVar5, property3, 0.0f));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.e = animatorSet2;
        animatorSet2.playTogether(arrayList);
        this.e.addListener(new ra8(this, (byte) 20));
        this.e.setDuration(320L);
        this.e.setInterpolator(i83.h);
        this.e.start();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.n4) {
            t3b[] t3bVarArr = this.c;
            t3bVarArr[0].invalidate();
            t3bVarArr[1].invalidate();
            this.d.invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v18.e().b(this, v18.n4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.e().n(this, v18.n4);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.a.layout(0, cm.m, i3 - i, i4 - i2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = cm.m;
        int i4 = this.s;
        int i5 = cm.q.y;
        if (i4 != i5) {
            this.s = i5;
            this.h = !this.h;
            a(this.d.getText(), false);
        }
        this.a.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2 - i3, 1073741824));
        setMeasuredDimension(size, size2);
    }
}
