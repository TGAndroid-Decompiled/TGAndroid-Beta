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
public final class ml8 extends FrameLayout implements uv7 {
    public final FrameLayout a;
    public final cvf b;
    public final hua[] c;
    public final vo d;
    public AnimatorSet e;
    public AnimatorSet f;
    public boolean h;
    public ValueAnimator n;
    public float r;
    public int s;

    public ml8(Activity activity) {
        super(activity);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a = frameLayout;
        frameLayout.setPadding(nm.M(56.0f), 0, 0, 0);
        addView(frameLayout, nqh.e(-1, -1, 119));
        cvf cvfVar = new cvf(activity, (byte) 1);
        this.b = cvfVar;
        cvfVar.setPivotX(nm.M(16.0f));
        cvfVar.setPadding(nm.M(16.0f), 0, 0, 0);
        cvfVar.setClipToPadding(false);
        frameLayout.addView(cvfVar, nqh.e(-1, -1, 119));
        this.c = new hua[2];
        for (int i = 0; i < 2; i++) {
            this.c[i] = new hua(activity);
            this.c[i].setGravity(19);
            this.c[i].setTextColor(-1);
            this.c[i].setTextSize(20);
            this.c[i].setTypeface(nm.o());
            this.c[i].setDrawablePadding(nm.M(4.0f));
            this.c[i].setScrollNonFitText(true);
            this.b.addView(this.c[i], nqh.e(-1, -2, 19));
        }
        vo voVar = new vo(activity, true, false, false);
        this.d = voVar;
        voVar.b(0.4f, 320L, h63.h);
        voVar.setTextSize(nm.M(14.0f));
        voVar.setGravity(19);
        voVar.setTextColor(-1);
        voVar.setEllipsizeByGradient(true);
        voVar.setImportantForAccessibility(1);
        voVar.setAccessibilityLiveRegion(1);
        this.a.addView(voVar, nqh.d(-1, 20.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f));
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
        vo voVar = this.d;
        if (z3 != z4) {
            this.h = z3;
            AnimatorSet animatorSet = this.f;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            Point point = nm.q;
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
            int M = nm.M(i - i2);
            float f5 = 0.87f;
            float f6 = 0.0f;
            cvf cvfVar = this.b;
            if (z) {
                ArrayList arrayList = new ArrayList();
                if (!isEmpty) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(voVar, View.ALPHA, f3));
                float[] fArr = {M};
                Property property = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(voVar, property, fArr));
                if (!isEmpty) {
                    f6 = nm.M(-12.0f);
                }
                arrayList.add(ObjectAnimator.ofFloat(cvfVar, property, f6));
                if (!isEmpty) {
                    f4 = 0.87f;
                } else {
                    f4 = 1.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(cvfVar, View.SCALE_X, f4));
                if (isEmpty) {
                    f5 = 1.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(cvfVar, View.SCALE_Y, f5));
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(arrayList);
                this.f.setInterpolator(h63.h);
                this.f.start();
            } else {
                if (!isEmpty) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                voVar.setAlpha(f);
                voVar.setTranslationY(M);
                if (!isEmpty) {
                    f6 = nm.M(-12.0f);
                }
                cvfVar.setTranslationY(f6);
                if (!isEmpty) {
                    f2 = 0.87f;
                } else {
                    f2 = 1.0f;
                }
                cvfVar.setScaleX(f2);
                if (isEmpty) {
                    f5 = 1.0f;
                }
                cvfVar.setScaleY(f5);
            }
        }
        voVar.c(charSequence, z, true);
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = null;
        }
        voVar.setContentDescription(charSequence);
    }

    public final void b(boolean z) {
        int i;
        int i2;
        hua[] huaVarArr = this.c;
        int i3 = 0;
        TextPaint paint = huaVarArr[0].getPaint();
        float O = nm.O(0.66f);
        if (z) {
            i = 1912602624;
        } else {
            i = 0;
        }
        paint.setShadowLayer(O, 0.0f, 1.0f, i);
        TextPaint paint2 = huaVarArr[1].getPaint();
        float O2 = nm.O(0.66f);
        if (z) {
            i2 = 1912602624;
        } else {
            i2 = 0;
        }
        paint2.setShadowLayer(O2, 0.0f, 1.0f, i2);
        uo drawable = this.d.getDrawable();
        float O3 = nm.O(0.66f);
        if (z) {
            i3 = 1912602624;
        }
        drawable.s(O3, 1.0f, i3);
    }

    public final void c(CharSequence charSequence) {
        boolean equals;
        hua[] huaVarArr = this.c;
        huaVarArr[1].setAlpha(0.0f);
        huaVarArr[1].setVisibility(8);
        CharSequence text = huaVarArr[0].getText();
        if (text == null) {
            equals = false;
        } else {
            equals = TextUtils.equals(text.toString(), charSequence.toString());
        }
        if (!equals) {
            hua huaVar = huaVarArr[0];
            huaVar.V = 0.0f;
            huaVar.b();
        }
        huaVarArr[0].k(charSequence);
        huaVarArr[0].setAlpha(1.0f);
        huaVarArr[0].setTranslationX(0.0f);
        huaVarArr[0].setTranslationY(0.0f);
    }

    public final void d(CharSequence charSequence, boolean z, boolean z2) {
        boolean equals;
        int i;
        Property property;
        hua[] huaVarArr = this.c;
        CharSequence text = huaVarArr[0].getText();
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
        hua huaVar = huaVarArr[1];
        hua huaVar2 = huaVarArr[0];
        huaVar.getClass();
        huaVar.V = huaVar2.V;
        huaVar.b();
        huaVarArr[1].k(huaVarArr[0].getText());
        huaVarArr[1].setRightPadding((int) this.r);
        hua huaVar3 = huaVarArr[0];
        huaVar3.V = 0.0f;
        huaVar3.b();
        huaVarArr[0].k(charSequence);
        int M = nm.M(8.0f);
        if (z2) {
            i = 1;
        } else {
            i = -1;
        }
        float f = M * i;
        huaVarArr[1].setTranslationX(0.0f);
        huaVarArr[1].setTranslationY(0.0f);
        if (z) {
            huaVarArr[0].setTranslationX(0.0f);
            huaVarArr[0].setTranslationY(-f);
        } else {
            huaVarArr[0].setTranslationX(-f);
            huaVarArr[0].setTranslationY(0.0f);
        }
        huaVarArr[0].setAlpha(0.0f);
        huaVarArr[1].setAlpha(1.0f);
        huaVarArr[0].setVisibility(0);
        huaVarArr[1].setVisibility(0);
        ArrayList arrayList = new ArrayList();
        Property property2 = View.ALPHA;
        arrayList.add(ObjectAnimator.ofFloat(huaVarArr[1], property2, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(huaVarArr[0], property2, 1.0f));
        hua huaVar4 = huaVarArr[1];
        Property property3 = View.TRANSLATION_X;
        Property property4 = View.TRANSLATION_Y;
        if (z) {
            property = property4;
        } else {
            property = property3;
        }
        arrayList.add(ObjectAnimator.ofFloat(huaVar4, property, f));
        hua huaVar5 = huaVarArr[0];
        if (z) {
            property3 = property4;
        }
        arrayList.add(ObjectAnimator.ofFloat(huaVar5, property3, 0.0f));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.e = animatorSet2;
        animatorSet2.playTogether(arrayList);
        this.e.addListener(new gx7(this, (byte) 23));
        this.e.setDuration(320L);
        this.e.setInterpolator(h63.h);
        this.e.start();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.r4) {
            hua[] huaVarArr = this.c;
            huaVarArr[0].invalidate();
            huaVarArr[1].invalidate();
            this.d.invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yv7.e().b(this, yv7.r4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv7.e().n(this, yv7.r4);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.a.layout(0, nm.m, i3 - i, i4 - i2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = nm.m;
        int i4 = this.s;
        int i5 = nm.q.y;
        if (i4 != i5) {
            this.s = i5;
            this.h = !this.h;
            a(this.d.getText(), false);
        }
        this.a.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2 - i3, 1073741824));
        setMeasuredDimension(size, size2);
    }
}
