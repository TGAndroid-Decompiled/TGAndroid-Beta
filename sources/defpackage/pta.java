package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
public final class pta extends FrameLayout {
    public final kua[] a;
    public kua b;
    public kua c;
    public CharSequence d;
    public int e;
    public int f;
    public Runnable h;
    public byte n;
    public final int[] r;
    public boolean s;
    public final qta w;

    public pta(qta qtaVar, Context context) {
        super(context);
        this.w = qtaVar;
        this.a = new kua[2];
        this.r = new int[2];
        setClipChildren(false);
    }

    public final void a(int i) {
        int i2;
        kua kuaVar = this.a[i];
        if (kuaVar != null) {
            this.r[i] = this.n;
            kuaVar.i(null);
            kuaVar.setLeftDrawable((Drawable) null);
            kuaVar.setDrawablePadding(am.M(4.0f));
            byte b = this.n;
            qta qtaVar = this.w;
            if (b == 1) {
                Drawable mutate = getContext().getDrawable(2131231259).mutate();
                mutate.setColorFilter(new PorterDuffColorFilter(qtaVar.p0, PorterDuff.Mode.SRC_IN));
                kuaVar.i(new InsetDrawable(mutate, -am.M(7.0f), 0, -am.M(7.0f), 0));
                kuaVar.setRightDrawableTopPadding(-am.M(1.0f));
                kuaVar.setDrawablePadding(am.M(6.0f));
            } else if (b != 2 && b != 3) {
            } else {
                Context context = getContext();
                if (this.n == 2) {
                    i2 = 2131230878;
                } else {
                    i2 = 2131230877;
                }
                Drawable mutate2 = context.getDrawable(i2).mutate();
                mutate2.setColorFilter(new PorterDuffColorFilter(qtaVar.p0, PorterDuff.Mode.SRC_IN));
                if (this.n == 2) {
                    kuaVar.i(mutate2);
                    kuaVar.setRightDrawableTopPadding(am.M(1.0f));
                    return;
                }
                kuaVar.setLeftDrawable(mutate2);
                kuaVar.setLeftDrawableTopPadding(am.M(1.0f));
            }
        }
    }

    public final kua b() {
        kua kuaVar = new kua(getContext());
        kuaVar.setGravity(17);
        kuaVar.setTextSize(14);
        kuaVar.setTextColor(this.w.q0);
        addView(kuaVar, b1f.e(-2, -2, 51));
        return kuaVar;
    }

    public final void c(int i) {
        kua[] kuaVarArr = this.a;
        if (kuaVarArr[i] != null) {
            return;
        }
        kua kuaVar = new kua(getContext());
        kuaVar.setGravity(17);
        kuaVar.setTypeface(am.o());
        kuaVar.setTextSize(17);
        qta qtaVar = this.w;
        kuaVar.setTextColor(qtaVar.p0);
        kuaVar.setEmojiColor(qtaVar.p0);
        kuaVar.setDrawablePadding(am.M(4.0f));
        kuaVar.setPadding(0, am.M(8.0f), 0, am.M(8.0f));
        kuaVar.setRightDrawableTopPadding(-am.M(1.0f));
        kuaVarArr[i] = kuaVar;
        if (this.n != 0) {
            a(i);
        }
        addView(kuaVar, 0, b1f.e(-2, -2, 51));
    }

    public final void d(CharSequence charSequence) {
        this.d = charSequence;
        kua kuaVar = this.c;
        int i = 8;
        if (kuaVar != null) {
            kuaVar.animate().cancel();
            this.c.setVisibility(8);
        }
        kua kuaVar2 = this.b;
        if (kuaVar2 == null) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            kuaVar2 = b();
            this.b = kuaVar2;
        }
        kuaVar2.animate().cancel();
        this.b.setAlpha(1.0f);
        this.b.setTranslationY(0.0f);
        this.b.k(charSequence);
        kua kuaVar3 = this.b;
        if (!TextUtils.isEmpty(charSequence)) {
            i = 0;
        }
        kuaVar3.setVisibility(i);
        requestLayout();
    }

    public final void e(CharSequence charSequence, boolean z, long j, r63 r63Var) {
        int M;
        c(0);
        c(1);
        kua[] kuaVarArr = this.a;
        kua kuaVar = kuaVarArr[0];
        kua kuaVar2 = kuaVarArr[1];
        kuaVarArr[0] = kuaVar2;
        kuaVarArr[1] = kuaVar;
        int[] iArr = this.r;
        int i = iArr[0];
        iArr[0] = iArr[1];
        iArr[1] = i;
        kuaVar2.animate().cancel();
        kuaVar2.k(charSequence);
        kuaVar2.setVisibility(0);
        kuaVar2.setAlpha(0.0f);
        int M2 = am.M(16.0f);
        if (!z) {
            M2 = -M2;
        }
        kuaVar2.setTranslationY(M2);
        kuaVar2.animate().alpha(1.0f).translationY(0.0f).setDuration(j).setInterpolator(r63Var).start();
        kuaVar.animate().cancel();
        ViewPropertyAnimator alpha = kuaVar.animate().alpha(0.0f);
        if (z) {
            M = -am.M(16.0f);
        } else {
            M = am.M(16.0f);
        }
        alpha.translationY(M).setDuration(j).setInterpolator(r63Var).withEndAction(new ota(kuaVar, (byte) 1)).start();
        requestLayout();
    }

    public final void f() {
        qta qtaVar;
        Drawable rightDrawable;
        int i = 0;
        while (true) {
            kua[] kuaVarArr = this.a;
            int length = kuaVarArr.length;
            qtaVar = this.w;
            if (i >= length) {
                break;
            }
            kua kuaVar = kuaVarArr[i];
            if (kuaVar != null) {
                kuaVar.setTextColor(qtaVar.p0);
                kuaVar.setEmojiColor(qtaVar.p0);
                int i2 = this.r[i];
                if (i2 != 0) {
                    if (i2 == 3) {
                        rightDrawable = kuaVar.getLeftDrawable();
                    } else {
                        rightDrawable = kuaVar.getRightDrawable();
                    }
                    if (rightDrawable != null) {
                        rightDrawable.setColorFilter(new PorterDuffColorFilter(qtaVar.p0, PorterDuff.Mode.SRC_IN));
                    }
                }
            }
            i++;
        }
        kua kuaVar2 = this.b;
        if (kuaVar2 != null) {
            kuaVar2.setTextColor(qtaVar.q0);
        }
        kua kuaVar3 = this.c;
        if (kuaVar3 != null) {
            kuaVar3.setTextColor(qtaVar.q0);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        int textHeight;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        kua kuaVar = this.b;
        if (kuaVar != null && kuaVar.getVisibility() != 8) {
            z2 = true;
        } else {
            z2 = false;
        }
        kua[] kuaVarArr = this.a;
        for (kua kuaVar2 : kuaVarArr) {
            if (kuaVar2 != null && kuaVar2.getVisibility() != 8) {
                if (z2) {
                    textHeight = am.M(5.0f) + (((i6 / 2) - kuaVar2.getTextHeight()) / 2);
                } else {
                    textHeight = (i6 - kuaVar2.getTextHeight()) / 2;
                }
                int measuredWidth = kuaVar2.getMeasuredWidth();
                int max = Math.max(this.e, Math.min((i5 - measuredWidth) / 2, (i5 - this.f) - measuredWidth));
                int paddingTop = textHeight - kuaVar2.getPaddingTop();
                kuaVar2.layout(max, paddingTop, kuaVar2.getMeasuredWidth() + max, kuaVar2.getMeasuredHeight() + paddingTop);
            }
        }
        if (z2) {
            kua[] kuaVarArr2 = {this.b, this.c};
            for (int i7 = 0; i7 < 2; i7++) {
                kua kuaVar3 = kuaVarArr2[i7];
                if (kuaVar3 != null && kuaVar3.getVisibility() != 8) {
                    int i8 = i6 / 2;
                    int textHeight2 = (((i8 - kuaVar3.getTextHeight()) / 2) + i8) - am.M(2.0f);
                    int measuredWidth2 = kuaVar3.getMeasuredWidth();
                    int max2 = Math.max(this.e, Math.min((i5 - measuredWidth2) / 2, (i5 - this.f) - measuredWidth2));
                    kuaVar3.layout(max2, textHeight2, kuaVar3.getMeasuredWidth() + max2, kuaVar3.getTextHeight() + textHeight2);
                }
            }
        }
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt != kuaVarArr[0] && childAt != kuaVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int i10 = layoutParams.leftMargin;
                int measuredHeight = (((i6 - childAt.getMeasuredHeight()) / 2) + layoutParams.topMargin) - layoutParams.bottomMargin;
                childAt.layout(i10, measuredHeight, childAt.getMeasuredWidth() + i10, childAt.getMeasuredHeight() + measuredHeight);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int max = Math.max(0, (size - this.e) - this.f);
        kua[] kuaVarArr = this.a;
        for (kua kuaVar : kuaVarArr) {
            if (kuaVar != null && kuaVar.getVisibility() != 8) {
                kuaVar.measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(kuaVar.getPaddingBottom() + kuaVar.getPaddingTop() + am.M(24.0f), Integer.MIN_VALUE));
            }
        }
        kua kuaVar2 = this.b;
        if (kuaVar2 != null && kuaVar2.getVisibility() != 8) {
            this.b.measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(am.M(20.0f), Integer.MIN_VALUE));
        }
        kua kuaVar3 = this.c;
        if (kuaVar3 != null && kuaVar3.getVisibility() != 8) {
            this.c.measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(am.M(20.0f), Integer.MIN_VALUE));
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != kuaVarArr[0] && childAt != kuaVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
                measureChildWithMargins(childAt, i, 0, i2, 0);
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        kua kuaVar = this.a[0];
        if (this.h != null && kuaVar != null && kuaVar.getVisibility() == 0) {
            float x = getX() + motionEvent.getX();
            float y = motionEvent.getY();
            qta qtaVar = this.w;
            if (x >= qta.n(qtaVar) && x <= qta.o(qtaVar) && y >= 0.0f && y <= getHeight()) {
                z = true;
            } else {
                z = false;
            }
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 3) {
                        return this.s;
                    }
                    this.s = false;
                    return true;
                }
                if (this.s && z) {
                    playSoundEffect(0);
                    this.h.run();
                }
                this.s = false;
                return true;
            }
            this.s = z;
            return z;
        }
        this.s = false;
        return false;
    }
}
