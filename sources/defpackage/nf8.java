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
public final class nf8 extends FrameLayout implements kp7 {
    public final FrameLayout a;
    public final b6 b;
    public final yoa[] c;
    public final jo d;
    public AnimatorSet e;
    public AnimatorSet f;
    public boolean h;
    public ValueAnimator n;
    public float r;
    public int s;

    public nf8(Activity activity) {
        super(activity);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a = frameLayout;
        frameLayout.setPadding(hm.L(56.0f), 0, 0, 0);
        addView(frameLayout, dve.e(-1, -1, 119));
        b6 b6Var = new b6(activity, (byte) 25);
        this.b = b6Var;
        b6Var.setPivotX(hm.L(16.0f));
        b6Var.setPadding(hm.L(16.0f), 0, 0, 0);
        b6Var.setClipToPadding(false);
        frameLayout.addView(b6Var, dve.e(-1, -1, 119));
        this.c = new yoa[2];
        for (int i = 0; i < 2; i++) {
            this.c[i] = new yoa(activity);
            this.c[i].setGravity(19);
            this.c[i].setTextColor(-1);
            this.c[i].setTextSize(20);
            this.c[i].setTypeface(hm.o());
            this.c[i].setDrawablePadding(hm.L(4.0f));
            this.c[i].setScrollNonFitText(true);
            this.b.addView(this.c[i], dve.e(-1, -2, 19));
        }
        jo joVar = new jo(activity, true, false, false);
        this.d = joVar;
        joVar.b(0.4f, 320L, r53.h);
        joVar.setTextSize(hm.L(14.0f));
        joVar.setGravity(19);
        joVar.setTextColor(-1);
        joVar.setEllipsizeByGradient(true);
        joVar.setImportantForAccessibility(1);
        joVar.setAccessibilityLiveRegion(1);
        this.a.addView(joVar, dve.d(-1, 20.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f));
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
        jo joVar = this.d;
        if (z3 != z4) {
            this.h = z3;
            AnimatorSet animatorSet = this.f;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            Point point = hm.q;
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
            int L = hm.L(i - i2);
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
                arrayList.add(ObjectAnimator.ofFloat(joVar, View.ALPHA, f3));
                float[] fArr = {L};
                Property property = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(joVar, property, fArr));
                if (!isEmpty) {
                    f6 = hm.L(-12.0f);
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
                this.f.setInterpolator(r53.h);
                this.f.start();
            } else {
                if (!isEmpty) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                joVar.setAlpha(f);
                joVar.setTranslationY(L);
                if (!isEmpty) {
                    f6 = hm.L(-12.0f);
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
        joVar.c(charSequence, z, true);
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = null;
        }
        joVar.setContentDescription(charSequence);
    }

    public final void b(boolean z) {
        int i;
        int i2;
        yoa[] yoaVarArr = this.c;
        int i3 = 0;
        TextPaint paint = yoaVarArr[0].getPaint();
        float N = hm.N(0.66f);
        if (z) {
            i = 1912602624;
        } else {
            i = 0;
        }
        paint.setShadowLayer(N, 0.0f, 1.0f, i);
        TextPaint paint2 = yoaVarArr[1].getPaint();
        float N2 = hm.N(0.66f);
        if (z) {
            i2 = 1912602624;
        } else {
            i2 = 0;
        }
        paint2.setShadowLayer(N2, 0.0f, 1.0f, i2);
        io drawable = this.d.getDrawable();
        float N3 = hm.N(0.66f);
        if (z) {
            i3 = 1912602624;
        }
        drawable.s(N3, 1.0f, i3);
    }

    public final void c(CharSequence charSequence) {
        boolean equals;
        yoa[] yoaVarArr = this.c;
        yoaVarArr[1].setAlpha(0.0f);
        yoaVarArr[1].setVisibility(8);
        CharSequence text = yoaVarArr[0].getText();
        if (text == null) {
            equals = false;
        } else {
            equals = TextUtils.equals(text.toString(), charSequence.toString());
        }
        if (!equals) {
            yoa yoaVar = yoaVarArr[0];
            yoaVar.S = 0.0f;
            yoaVar.b();
        }
        yoaVarArr[0].k(charSequence);
        yoaVarArr[0].setAlpha(1.0f);
        yoaVarArr[0].setTranslationX(0.0f);
        yoaVarArr[0].setTranslationY(0.0f);
    }

    public final void d(CharSequence charSequence, boolean z, boolean z2) {
        boolean equals;
        int i;
        Property property;
        yoa[] yoaVarArr = this.c;
        CharSequence text = yoaVarArr[0].getText();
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
        yoa yoaVar = yoaVarArr[1];
        yoa yoaVar2 = yoaVarArr[0];
        yoaVar.getClass();
        yoaVar.S = yoaVar2.S;
        yoaVar.b();
        yoaVarArr[1].k(yoaVarArr[0].getText());
        yoaVarArr[1].setRightPadding((int) this.r);
        yoa yoaVar3 = yoaVarArr[0];
        yoaVar3.S = 0.0f;
        yoaVar3.b();
        yoaVarArr[0].k(charSequence);
        int L = hm.L(8.0f);
        if (z2) {
            i = 1;
        } else {
            i = -1;
        }
        float f = L * i;
        yoaVarArr[1].setTranslationX(0.0f);
        yoaVarArr[1].setTranslationY(0.0f);
        if (z) {
            yoaVarArr[0].setTranslationX(0.0f);
            yoaVarArr[0].setTranslationY(-f);
        } else {
            yoaVarArr[0].setTranslationX(-f);
            yoaVarArr[0].setTranslationY(0.0f);
        }
        yoaVarArr[0].setAlpha(0.0f);
        yoaVarArr[1].setAlpha(1.0f);
        yoaVarArr[0].setVisibility(0);
        yoaVarArr[1].setVisibility(0);
        ArrayList arrayList = new ArrayList();
        Property property2 = View.ALPHA;
        arrayList.add(ObjectAnimator.ofFloat(yoaVarArr[1], property2, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(yoaVarArr[0], property2, 1.0f));
        yoa yoaVar4 = yoaVarArr[1];
        Property property3 = View.TRANSLATION_X;
        Property property4 = View.TRANSLATION_Y;
        if (z) {
            property = property4;
        } else {
            property = property3;
        }
        arrayList.add(ObjectAnimator.ofFloat(yoaVar4, property, f));
        yoa yoaVar5 = yoaVarArr[0];
        if (z) {
            property3 = property4;
        }
        arrayList.add(ObjectAnimator.ofFloat(yoaVar5, property3, 0.0f));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.e = animatorSet2;
        animatorSet2.playTogether(arrayList);
        this.e.addListener(new t88(this, (byte) 13));
        this.e.setDuration(320L);
        this.e.setInterpolator(r53.h);
        this.e.start();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.l4) {
            yoa[] yoaVarArr = this.c;
            yoaVarArr[0].invalidate();
            yoaVarArr[1].invalidate();
            this.d.invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        op7.e().b(this, op7.l4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        op7.e().n(this, op7.l4);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.a.layout(0, hm.m, i3 - i, i4 - i2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = hm.m;
        int i4 = this.s;
        int i5 = hm.q.y;
        if (i4 != i5) {
            this.s = i5;
            this.h = !this.h;
            a(this.d.getText(), false);
        }
        this.a.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2 - i3, 1073741824));
        setMeasuredDimension(size, size2);
    }
}
