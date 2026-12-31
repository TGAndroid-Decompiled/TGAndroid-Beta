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
public final class ji8 extends FrameLayout implements ss7 {
    public final FrameLayout a;
    public final r6g b;
    public final kpa[] c;
    public final xo d;
    public AnimatorSet e;
    public AnimatorSet f;
    public boolean h;
    public ValueAnimator n;
    public float r;
    public int s;

    public ji8(Activity activity) {
        super(activity);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a = frameLayout;
        frameLayout.setPadding(pm.M(56.0f), 0, 0, 0);
        addView(frameLayout, g2i.e(-1, -1, 119));
        r6g r6gVar = new r6g(activity, (byte) 1);
        this.b = r6gVar;
        r6gVar.setPivotX(pm.M(16.0f));
        r6gVar.setPadding(pm.M(16.0f), 0, 0, 0);
        r6gVar.setClipToPadding(false);
        frameLayout.addView(r6gVar, g2i.e(-1, -1, 119));
        this.c = new kpa[2];
        for (int i = 0; i < 2; i++) {
            this.c[i] = new kpa(activity);
            this.c[i].setGravity(19);
            this.c[i].setTextColor(-1);
            this.c[i].setTextSize(20);
            this.c[i].setTypeface(pm.o());
            this.c[i].setDrawablePadding(pm.M(4.0f));
            this.c[i].setScrollNonFitText(true);
            this.b.addView(this.c[i], g2i.e(-1, -2, 19));
        }
        xo xoVar = new xo(activity, true, false, false);
        this.d = xoVar;
        xoVar.b(0.4f, 320L, t43.h);
        xoVar.setTextSize(pm.M(14.0f));
        xoVar.setGravity(19);
        xoVar.setTextColor(-1);
        xoVar.setEllipsizeByGradient(true);
        xoVar.setImportantForAccessibility(1);
        xoVar.setAccessibilityLiveRegion(1);
        this.a.addView(xoVar, g2i.d(-1, 20.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f));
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
        xo xoVar = this.d;
        if (z3 != z4) {
            this.h = z3;
            AnimatorSet animatorSet = this.f;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            Point point = pm.q;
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
            int M = pm.M(i - i2);
            float f5 = 0.87f;
            float f6 = 0.0f;
            r6g r6gVar = this.b;
            if (z) {
                ArrayList arrayList = new ArrayList();
                if (!isEmpty) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(xoVar, View.ALPHA, f3));
                float[] fArr = {M};
                Property property = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(xoVar, property, fArr));
                if (!isEmpty) {
                    f6 = pm.M(-12.0f);
                }
                arrayList.add(ObjectAnimator.ofFloat(r6gVar, property, f6));
                if (!isEmpty) {
                    f4 = 0.87f;
                } else {
                    f4 = 1.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(r6gVar, View.SCALE_X, f4));
                if (isEmpty) {
                    f5 = 1.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(r6gVar, View.SCALE_Y, f5));
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(arrayList);
                this.f.setInterpolator(t43.h);
                this.f.start();
            } else {
                if (!isEmpty) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                xoVar.setAlpha(f);
                xoVar.setTranslationY(M);
                if (!isEmpty) {
                    f6 = pm.M(-12.0f);
                }
                r6gVar.setTranslationY(f6);
                if (!isEmpty) {
                    f2 = 0.87f;
                } else {
                    f2 = 1.0f;
                }
                r6gVar.setScaleX(f2);
                if (isEmpty) {
                    f5 = 1.0f;
                }
                r6gVar.setScaleY(f5);
            }
        }
        xoVar.c(charSequence, z, true);
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = null;
        }
        xoVar.setContentDescription(charSequence);
    }

    public final void b(boolean z) {
        int i;
        int i2;
        kpa[] kpaVarArr = this.c;
        int i3 = 0;
        TextPaint paint = kpaVarArr[0].getPaint();
        float O = pm.O(0.66f);
        if (z) {
            i = 1912602624;
        } else {
            i = 0;
        }
        paint.setShadowLayer(O, 0.0f, 1.0f, i);
        TextPaint paint2 = kpaVarArr[1].getPaint();
        float O2 = pm.O(0.66f);
        if (z) {
            i2 = 1912602624;
        } else {
            i2 = 0;
        }
        paint2.setShadowLayer(O2, 0.0f, 1.0f, i2);
        wo drawable = this.d.getDrawable();
        float O3 = pm.O(0.66f);
        if (z) {
            i3 = 1912602624;
        }
        drawable.s(O3, 1.0f, i3);
    }

    public final void c(CharSequence charSequence) {
        boolean equals;
        kpa[] kpaVarArr = this.c;
        kpaVarArr[1].setAlpha(0.0f);
        kpaVarArr[1].setVisibility(8);
        CharSequence text = kpaVarArr[0].getText();
        if (text == null) {
            equals = false;
        } else {
            equals = TextUtils.equals(text.toString(), charSequence.toString());
        }
        if (!equals) {
            kpa kpaVar = kpaVarArr[0];
            kpaVar.V = 0.0f;
            kpaVar.b();
        }
        kpaVarArr[0].k(charSequence);
        kpaVarArr[0].setAlpha(1.0f);
        kpaVarArr[0].setTranslationX(0.0f);
        kpaVarArr[0].setTranslationY(0.0f);
    }

    public final void d(CharSequence charSequence, boolean z, boolean z2) {
        boolean equals;
        int i;
        Property property;
        kpa[] kpaVarArr = this.c;
        CharSequence text = kpaVarArr[0].getText();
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
        kpa kpaVar = kpaVarArr[1];
        kpa kpaVar2 = kpaVarArr[0];
        kpaVar.getClass();
        kpaVar.V = kpaVar2.V;
        kpaVar.b();
        kpaVarArr[1].k(kpaVarArr[0].getText());
        kpaVarArr[1].setRightPadding((int) this.r);
        kpa kpaVar3 = kpaVarArr[0];
        kpaVar3.V = 0.0f;
        kpaVar3.b();
        kpaVarArr[0].k(charSequence);
        int M = pm.M(8.0f);
        if (z2) {
            i = 1;
        } else {
            i = -1;
        }
        float f = M * i;
        kpaVarArr[1].setTranslationX(0.0f);
        kpaVarArr[1].setTranslationY(0.0f);
        if (z) {
            kpaVarArr[0].setTranslationX(0.0f);
            kpaVarArr[0].setTranslationY(-f);
        } else {
            kpaVarArr[0].setTranslationX(-f);
            kpaVarArr[0].setTranslationY(0.0f);
        }
        kpaVarArr[0].setAlpha(0.0f);
        kpaVarArr[1].setAlpha(1.0f);
        kpaVarArr[0].setVisibility(0);
        kpaVarArr[1].setVisibility(0);
        ArrayList arrayList = new ArrayList();
        Property property2 = View.ALPHA;
        arrayList.add(ObjectAnimator.ofFloat(kpaVarArr[1], property2, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(kpaVarArr[0], property2, 1.0f));
        kpa kpaVar4 = kpaVarArr[1];
        Property property3 = View.TRANSLATION_X;
        Property property4 = View.TRANSLATION_Y;
        if (z) {
            property = property4;
        } else {
            property = property3;
        }
        arrayList.add(ObjectAnimator.ofFloat(kpaVar4, property, f));
        kpa kpaVar5 = kpaVarArr[0];
        if (z) {
            property3 = property4;
        }
        arrayList.add(ObjectAnimator.ofFloat(kpaVar5, property3, 0.0f));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.e = animatorSet2;
        animatorSet2.playTogether(arrayList);
        this.e.addListener(new eu7(this, (byte) 23));
        this.e.setDuration(320L);
        this.e.setInterpolator(t43.h);
        this.e.start();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.r4) {
            kpa[] kpaVarArr = this.c;
            kpaVarArr[0].invalidate();
            kpaVarArr[1].invalidate();
            this.d.invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ws7.e().b(this, ws7.r4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.e().n(this, ws7.r4);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.a.layout(0, pm.m, i3 - i, i4 - i2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = pm.m;
        int i4 = this.s;
        int i5 = pm.q.y;
        if (i4 != i5) {
            this.s = i5;
            this.h = !this.h;
            a(this.d.getText(), false);
        }
        this.a.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2 - i3, 1073741824));
        setMeasuredDimension(size, size2);
    }
}
