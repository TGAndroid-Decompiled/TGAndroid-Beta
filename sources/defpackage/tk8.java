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
public final class tk8 extends FrameLayout implements nu7 {
    public final FrameLayout a;
    public final b6 b;
    public final kua[] c;
    public final io d;
    public AnimatorSet e;
    public AnimatorSet f;
    public boolean h;
    public ValueAnimator n;
    public float r;
    public int s;

    public tk8(Activity activity) {
        super(activity);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a = frameLayout;
        frameLayout.setPadding(am.M(56.0f), 0, 0, 0);
        addView(frameLayout, b1f.e(-1, -1, 119));
        b6 b6Var = new b6(activity, (byte) 25);
        this.b = b6Var;
        b6Var.setPivotX(am.M(16.0f));
        b6Var.setPadding(am.M(16.0f), 0, 0, 0);
        b6Var.setClipToPadding(false);
        frameLayout.addView(b6Var, b1f.e(-1, -1, 119));
        this.c = new kua[2];
        for (int i = 0; i < 2; i++) {
            this.c[i] = new kua(activity);
            this.c[i].setGravity(19);
            this.c[i].setTextColor(-1);
            this.c[i].setTextSize(20);
            this.c[i].setTypeface(am.o());
            this.c[i].setDrawablePadding(am.M(4.0f));
            this.c[i].setScrollNonFitText(true);
            this.b.addView(this.c[i], b1f.e(-1, -2, 19));
        }
        io ioVar = new io(activity, true, false, false);
        this.d = ioVar;
        ioVar.b(0.4f, 320L, r63.h);
        ioVar.setTextSize(am.M(14.0f));
        ioVar.setGravity(19);
        ioVar.setTextColor(-1);
        ioVar.setEllipsizeByGradient(true);
        ioVar.setImportantForAccessibility(1);
        ioVar.setAccessibilityLiveRegion(1);
        this.a.addView(ioVar, b1f.d(-1, 20.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f));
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
        io ioVar = this.d;
        if (z3 != z4) {
            this.h = z3;
            AnimatorSet animatorSet = this.f;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            Point point = am.q;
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
            int M = am.M(i - i2);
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
                arrayList.add(ObjectAnimator.ofFloat(ioVar, View.ALPHA, f3));
                float[] fArr = {M};
                Property property = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(ioVar, property, fArr));
                if (!isEmpty) {
                    f6 = am.M(-12.0f);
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
                this.f.setInterpolator(r63.h);
                this.f.start();
            } else {
                if (!isEmpty) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                ioVar.setAlpha(f);
                ioVar.setTranslationY(M);
                if (!isEmpty) {
                    f6 = am.M(-12.0f);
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
        ioVar.c(charSequence, z, true);
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = null;
        }
        ioVar.setContentDescription(charSequence);
    }

    public final void b(boolean z) {
        int i;
        int i2;
        kua[] kuaVarArr = this.c;
        int i3 = 0;
        TextPaint paint = kuaVarArr[0].getPaint();
        float O = am.O(0.66f);
        if (z) {
            i = 1912602624;
        } else {
            i = 0;
        }
        paint.setShadowLayer(O, 0.0f, 1.0f, i);
        TextPaint paint2 = kuaVarArr[1].getPaint();
        float O2 = am.O(0.66f);
        if (z) {
            i2 = 1912602624;
        } else {
            i2 = 0;
        }
        paint2.setShadowLayer(O2, 0.0f, 1.0f, i2);
        ho drawable = this.d.getDrawable();
        float O3 = am.O(0.66f);
        if (z) {
            i3 = 1912602624;
        }
        drawable.s(O3, 1.0f, i3);
    }

    public final void c(CharSequence charSequence) {
        boolean equals;
        kua[] kuaVarArr = this.c;
        kuaVarArr[1].setAlpha(0.0f);
        kuaVarArr[1].setVisibility(8);
        CharSequence text = kuaVarArr[0].getText();
        if (text == null) {
            equals = false;
        } else {
            equals = TextUtils.equals(text.toString(), charSequence.toString());
        }
        if (!equals) {
            kua kuaVar = kuaVarArr[0];
            kuaVar.S = 0.0f;
            kuaVar.b();
        }
        kuaVarArr[0].k(charSequence);
        kuaVarArr[0].setAlpha(1.0f);
        kuaVarArr[0].setTranslationX(0.0f);
        kuaVarArr[0].setTranslationY(0.0f);
    }

    public final void d(CharSequence charSequence, boolean z, boolean z2) {
        boolean equals;
        int i;
        Property property;
        kua[] kuaVarArr = this.c;
        CharSequence text = kuaVarArr[0].getText();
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
        kua kuaVar = kuaVarArr[1];
        kua kuaVar2 = kuaVarArr[0];
        kuaVar.getClass();
        kuaVar.S = kuaVar2.S;
        kuaVar.b();
        kuaVarArr[1].k(kuaVarArr[0].getText());
        kuaVarArr[1].setRightPadding((int) this.r);
        kua kuaVar3 = kuaVarArr[0];
        kuaVar3.S = 0.0f;
        kuaVar3.b();
        kuaVarArr[0].k(charSequence);
        int M = am.M(8.0f);
        if (z2) {
            i = 1;
        } else {
            i = -1;
        }
        float f = M * i;
        kuaVarArr[1].setTranslationX(0.0f);
        kuaVarArr[1].setTranslationY(0.0f);
        if (z) {
            kuaVarArr[0].setTranslationX(0.0f);
            kuaVarArr[0].setTranslationY(-f);
        } else {
            kuaVarArr[0].setTranslationX(-f);
            kuaVarArr[0].setTranslationY(0.0f);
        }
        kuaVarArr[0].setAlpha(0.0f);
        kuaVarArr[1].setAlpha(1.0f);
        kuaVarArr[0].setVisibility(0);
        kuaVarArr[1].setVisibility(0);
        ArrayList arrayList = new ArrayList();
        Property property2 = View.ALPHA;
        arrayList.add(ObjectAnimator.ofFloat(kuaVarArr[1], property2, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(kuaVarArr[0], property2, 1.0f));
        kua kuaVar4 = kuaVarArr[1];
        Property property3 = View.TRANSLATION_X;
        Property property4 = View.TRANSLATION_Y;
        if (z) {
            property = property4;
        } else {
            property = property3;
        }
        arrayList.add(ObjectAnimator.ofFloat(kuaVar4, property, f));
        kua kuaVar5 = kuaVarArr[0];
        if (z) {
            property3 = property4;
        }
        arrayList.add(ObjectAnimator.ofFloat(kuaVar5, property3, 0.0f));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.e = animatorSet2;
        animatorSet2.playTogether(arrayList);
        this.e.addListener(new j48(this, (byte) 19));
        this.e.setDuration(320L);
        this.e.setInterpolator(r63.h);
        this.e.start();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.n4) {
            kua[] kuaVarArr = this.c;
            kuaVarArr[0].invalidate();
            kuaVarArr[1].invalidate();
            this.d.invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ru7.e().b(this, ru7.n4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ru7.e().n(this, ru7.n4);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.a.layout(0, am.m, i3 - i, i4 - i2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = am.m;
        int i4 = this.s;
        int i5 = am.q.y;
        if (i4 != i5) {
            this.s = i5;
            this.h = !this.h;
            a(this.d.getText(), false);
        }
        this.a.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2 - i3, 1073741824));
        setMeasuredDimension(size, size2);
    }
}
