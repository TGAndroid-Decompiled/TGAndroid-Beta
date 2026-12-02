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
public final class gi8 extends FrameLayout implements as7 {
    public final FrameLayout a;
    public final b6 b;
    public final ura[] c;
    public final un d;
    public AnimatorSet e;
    public AnimatorSet f;
    public boolean h;
    public ValueAnimator n;
    public float r;
    public int s;

    public gi8(Activity activity) {
        super(activity);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a = frameLayout;
        frameLayout.setPadding(ol.M(56.0f), 0, 0, 0);
        addView(frameLayout, tye.e(-1, -1, 119));
        b6 b6Var = new b6(activity, (byte) 25);
        this.b = b6Var;
        b6Var.setPivotX(ol.M(16.0f));
        b6Var.setPadding(ol.M(16.0f), 0, 0, 0);
        b6Var.setClipToPadding(false);
        frameLayout.addView(b6Var, tye.e(-1, -1, 119));
        this.c = new ura[2];
        for (int i = 0; i < 2; i++) {
            this.c[i] = new ura(activity);
            this.c[i].setGravity(19);
            this.c[i].setTextColor(-1);
            this.c[i].setTextSize(20);
            this.c[i].setTypeface(ol.o());
            this.c[i].setDrawablePadding(ol.M(4.0f));
            this.c[i].setScrollNonFitText(true);
            this.b.addView(this.c[i], tye.e(-1, -2, 19));
        }
        un unVar = new un(activity, true, false, false);
        this.d = unVar;
        unVar.b(0.4f, 320L, j63.h);
        unVar.setTextSize(ol.M(14.0f));
        unVar.setGravity(19);
        unVar.setTextColor(-1);
        unVar.setEllipsizeByGradient(true);
        unVar.setImportantForAccessibility(1);
        unVar.setAccessibilityLiveRegion(1);
        this.a.addView(unVar, tye.d(-1, 20.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f));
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
        un unVar = this.d;
        if (z3 != z4) {
            this.h = z3;
            AnimatorSet animatorSet = this.f;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            Point point = ol.q;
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
            int M = ol.M(i - i2);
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
                arrayList.add(ObjectAnimator.ofFloat(unVar, View.ALPHA, f3));
                float[] fArr = {M};
                Property property = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(unVar, property, fArr));
                if (!isEmpty) {
                    f6 = ol.M(-12.0f);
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
                this.f.setInterpolator(j63.h);
                this.f.start();
            } else {
                if (!isEmpty) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                unVar.setAlpha(f);
                unVar.setTranslationY(M);
                if (!isEmpty) {
                    f6 = ol.M(-12.0f);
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
        unVar.c(charSequence, z, true);
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = null;
        }
        unVar.setContentDescription(charSequence);
    }

    public final void b(boolean z) {
        int i;
        int i2;
        ura[] uraVarArr = this.c;
        int i3 = 0;
        TextPaint paint = uraVarArr[0].getPaint();
        float O = ol.O(0.66f);
        if (z) {
            i = 1912602624;
        } else {
            i = 0;
        }
        paint.setShadowLayer(O, 0.0f, 1.0f, i);
        TextPaint paint2 = uraVarArr[1].getPaint();
        float O2 = ol.O(0.66f);
        if (z) {
            i2 = 1912602624;
        } else {
            i2 = 0;
        }
        paint2.setShadowLayer(O2, 0.0f, 1.0f, i2);
        tn drawable = this.d.getDrawable();
        float O3 = ol.O(0.66f);
        if (z) {
            i3 = 1912602624;
        }
        drawable.s(O3, 1.0f, i3);
    }

    public final void c(CharSequence charSequence) {
        boolean equals;
        ura[] uraVarArr = this.c;
        uraVarArr[1].setAlpha(0.0f);
        uraVarArr[1].setVisibility(8);
        CharSequence text = uraVarArr[0].getText();
        if (text == null) {
            equals = false;
        } else {
            equals = TextUtils.equals(text.toString(), charSequence.toString());
        }
        if (!equals) {
            ura uraVar = uraVarArr[0];
            uraVar.S = 0.0f;
            uraVar.b();
        }
        uraVarArr[0].k(charSequence);
        uraVarArr[0].setAlpha(1.0f);
        uraVarArr[0].setTranslationX(0.0f);
        uraVarArr[0].setTranslationY(0.0f);
    }

    public final void d(CharSequence charSequence, boolean z, boolean z2) {
        boolean equals;
        int i;
        Property property;
        ura[] uraVarArr = this.c;
        CharSequence text = uraVarArr[0].getText();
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
        ura uraVar = uraVarArr[1];
        ura uraVar2 = uraVarArr[0];
        uraVar.getClass();
        uraVar.S = uraVar2.S;
        uraVar.b();
        uraVarArr[1].k(uraVarArr[0].getText());
        uraVarArr[1].setRightPadding((int) this.r);
        ura uraVar3 = uraVarArr[0];
        uraVar3.S = 0.0f;
        uraVar3.b();
        uraVarArr[0].k(charSequence);
        int M = ol.M(8.0f);
        if (z2) {
            i = 1;
        } else {
            i = -1;
        }
        float f = M * i;
        uraVarArr[1].setTranslationX(0.0f);
        uraVarArr[1].setTranslationY(0.0f);
        if (z) {
            uraVarArr[0].setTranslationX(0.0f);
            uraVarArr[0].setTranslationY(-f);
        } else {
            uraVarArr[0].setTranslationX(-f);
            uraVarArr[0].setTranslationY(0.0f);
        }
        uraVarArr[0].setAlpha(0.0f);
        uraVarArr[1].setAlpha(1.0f);
        uraVarArr[0].setVisibility(0);
        uraVarArr[1].setVisibility(0);
        ArrayList arrayList = new ArrayList();
        Property property2 = View.ALPHA;
        arrayList.add(ObjectAnimator.ofFloat(uraVarArr[1], property2, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(uraVarArr[0], property2, 1.0f));
        ura uraVar4 = uraVarArr[1];
        Property property3 = View.TRANSLATION_X;
        Property property4 = View.TRANSLATION_Y;
        if (z) {
            property = property4;
        } else {
            property = property3;
        }
        arrayList.add(ObjectAnimator.ofFloat(uraVar4, property, f));
        ura uraVar5 = uraVarArr[0];
        if (z) {
            property3 = property4;
        }
        arrayList.add(ObjectAnimator.ofFloat(uraVar5, property3, 0.0f));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.e = animatorSet2;
        animatorSet2.playTogether(arrayList);
        this.e.addListener(new kb8(this, (byte) 13));
        this.e.setDuration(320L);
        this.e.setInterpolator(j63.h);
        this.e.start();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.l4) {
            ura[] uraVarArr = this.c;
            uraVarArr[0].invalidate();
            uraVarArr[1].invalidate();
            this.d.invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        es7.e().b(this, es7.l4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7.e().n(this, es7.l4);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.a.layout(0, ol.m, i3 - i, i4 - i2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = ol.m;
        int i4 = this.s;
        int i5 = ol.q.y;
        if (i4 != i5) {
            this.s = i5;
            this.h = !this.h;
            a(this.d.getText(), false);
        }
        this.a.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2 - i3, 1073741824));
        setMeasuredDimension(size, size2);
    }
}
