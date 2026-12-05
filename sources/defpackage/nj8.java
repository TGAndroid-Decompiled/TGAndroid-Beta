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
public final class nj8 extends FrameLayout implements nt7 {
    public final FrameLayout a;
    public final b6 b;
    public final gta[] c;
    public final vn d;
    public AnimatorSet e;
    public AnimatorSet f;
    public boolean h;
    public ValueAnimator n;
    public float r;
    public int s;

    public nj8(Activity activity) {
        super(activity);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a = frameLayout;
        frameLayout.setPadding(pl.M(56.0f), 0, 0, 0);
        addView(frameLayout, j0f.e(-1, -1, 119));
        b6 b6Var = new b6(activity, (byte) 25);
        this.b = b6Var;
        b6Var.setPivotX(pl.M(16.0f));
        b6Var.setPadding(pl.M(16.0f), 0, 0, 0);
        b6Var.setClipToPadding(false);
        frameLayout.addView(b6Var, j0f.e(-1, -1, 119));
        this.c = new gta[2];
        for (int i = 0; i < 2; i++) {
            this.c[i] = new gta(activity);
            this.c[i].setGravity(19);
            this.c[i].setTextColor(-1);
            this.c[i].setTextSize(20);
            this.c[i].setTypeface(pl.o());
            this.c[i].setDrawablePadding(pl.M(4.0f));
            this.c[i].setScrollNonFitText(true);
            this.b.addView(this.c[i], j0f.e(-1, -2, 19));
        }
        vn vnVar = new vn(activity, true, false, false);
        this.d = vnVar;
        vnVar.b(0.4f, 320L, j63.h);
        vnVar.setTextSize(pl.M(14.0f));
        vnVar.setGravity(19);
        vnVar.setTextColor(-1);
        vnVar.setEllipsizeByGradient(true);
        vnVar.setImportantForAccessibility(1);
        vnVar.setAccessibilityLiveRegion(1);
        this.a.addView(vnVar, j0f.d(-1, 20.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f));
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
        vn vnVar = this.d;
        if (z3 != z4) {
            this.h = z3;
            AnimatorSet animatorSet = this.f;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            Point point = pl.q;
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
            int M = pl.M(i - i2);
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
                arrayList.add(ObjectAnimator.ofFloat(vnVar, View.ALPHA, f3));
                float[] fArr = {M};
                Property property = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(vnVar, property, fArr));
                if (!isEmpty) {
                    f6 = pl.M(-12.0f);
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
                vnVar.setAlpha(f);
                vnVar.setTranslationY(M);
                if (!isEmpty) {
                    f6 = pl.M(-12.0f);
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
        vnVar.c(charSequence, z, true);
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = null;
        }
        vnVar.setContentDescription(charSequence);
    }

    public final void b(boolean z) {
        int i;
        int i2;
        gta[] gtaVarArr = this.c;
        int i3 = 0;
        TextPaint paint = gtaVarArr[0].getPaint();
        float O = pl.O(0.66f);
        if (z) {
            i = 1912602624;
        } else {
            i = 0;
        }
        paint.setShadowLayer(O, 0.0f, 1.0f, i);
        TextPaint paint2 = gtaVarArr[1].getPaint();
        float O2 = pl.O(0.66f);
        if (z) {
            i2 = 1912602624;
        } else {
            i2 = 0;
        }
        paint2.setShadowLayer(O2, 0.0f, 1.0f, i2);
        un drawable = this.d.getDrawable();
        float O3 = pl.O(0.66f);
        if (z) {
            i3 = 1912602624;
        }
        drawable.s(O3, 1.0f, i3);
    }

    public final void c(CharSequence charSequence) {
        boolean equals;
        gta[] gtaVarArr = this.c;
        gtaVarArr[1].setAlpha(0.0f);
        gtaVarArr[1].setVisibility(8);
        CharSequence text = gtaVarArr[0].getText();
        if (text == null) {
            equals = false;
        } else {
            equals = TextUtils.equals(text.toString(), charSequence.toString());
        }
        if (!equals) {
            gta gtaVar = gtaVarArr[0];
            gtaVar.S = 0.0f;
            gtaVar.b();
        }
        gtaVarArr[0].k(charSequence);
        gtaVarArr[0].setAlpha(1.0f);
        gtaVarArr[0].setTranslationX(0.0f);
        gtaVarArr[0].setTranslationY(0.0f);
    }

    public final void d(CharSequence charSequence, boolean z, boolean z2) {
        boolean equals;
        int i;
        Property property;
        gta[] gtaVarArr = this.c;
        CharSequence text = gtaVarArr[0].getText();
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
        gta gtaVar = gtaVarArr[1];
        gta gtaVar2 = gtaVarArr[0];
        gtaVar.getClass();
        gtaVar.S = gtaVar2.S;
        gtaVar.b();
        gtaVarArr[1].k(gtaVarArr[0].getText());
        gtaVarArr[1].setRightPadding((int) this.r);
        gta gtaVar3 = gtaVarArr[0];
        gtaVar3.S = 0.0f;
        gtaVar3.b();
        gtaVarArr[0].k(charSequence);
        int M = pl.M(8.0f);
        if (z2) {
            i = 1;
        } else {
            i = -1;
        }
        float f = M * i;
        gtaVarArr[1].setTranslationX(0.0f);
        gtaVarArr[1].setTranslationY(0.0f);
        if (z) {
            gtaVarArr[0].setTranslationX(0.0f);
            gtaVarArr[0].setTranslationY(-f);
        } else {
            gtaVarArr[0].setTranslationX(-f);
            gtaVarArr[0].setTranslationY(0.0f);
        }
        gtaVarArr[0].setAlpha(0.0f);
        gtaVarArr[1].setAlpha(1.0f);
        gtaVarArr[0].setVisibility(0);
        gtaVarArr[1].setVisibility(0);
        ArrayList arrayList = new ArrayList();
        Property property2 = View.ALPHA;
        arrayList.add(ObjectAnimator.ofFloat(gtaVarArr[1], property2, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(gtaVarArr[0], property2, 1.0f));
        gta gtaVar4 = gtaVarArr[1];
        Property property3 = View.TRANSLATION_X;
        Property property4 = View.TRANSLATION_Y;
        if (z) {
            property = property4;
        } else {
            property = property3;
        }
        arrayList.add(ObjectAnimator.ofFloat(gtaVar4, property, f));
        gta gtaVar5 = gtaVarArr[0];
        if (z) {
            property3 = property4;
        }
        arrayList.add(ObjectAnimator.ofFloat(gtaVar5, property3, 0.0f));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.e = animatorSet2;
        animatorSet2.playTogether(arrayList);
        this.e.addListener(new e58(this, (byte) 17));
        this.e.setDuration(320L);
        this.e.setInterpolator(j63.h);
        this.e.start();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.n4) {
            gta[] gtaVarArr = this.c;
            gtaVarArr[0].invalidate();
            gtaVarArr[1].invalidate();
            this.d.invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rt7.e().b(this, rt7.n4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rt7.e().n(this, rt7.n4);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.a.layout(0, pl.m, i3 - i, i4 - i2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = pl.m;
        int i4 = this.s;
        int i5 = pl.q.y;
        if (i4 != i5) {
            this.s = i5;
            this.h = !this.h;
            a(this.d.getText(), false);
        }
        this.a.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2 - i3, 1073741824));
        setMeasuredDimension(size, size2);
    }
}
