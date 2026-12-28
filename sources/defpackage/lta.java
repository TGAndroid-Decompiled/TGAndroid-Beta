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
public final class lta extends FrameLayout {
    public final hua[] a;
    public hua b;
    public hua c;
    public CharSequence d;
    public int e;
    public int f;
    public Runnable h;
    public byte n;
    public final int[] r;
    public boolean s;
    public final mta w;

    public lta(mta mtaVar, Context context) {
        super(context);
        this.w = mtaVar;
        this.a = new hua[2];
        this.r = new int[2];
        setClipChildren(false);
    }

    public static void d(hua huaVar, int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE);
        huaVar.forceLayout();
        huaVar.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), makeMeasureSpec);
        int min = Math.min(i, huaVar.getPaddingRight() + huaVar.getSideDrawablesSize() + huaVar.getTextWidth() + huaVar.getPaddingLeft());
        if (min != huaVar.getMeasuredWidth()) {
            huaVar.measure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), makeMeasureSpec);
        }
    }

    public final void a(int i) {
        int i2;
        hua huaVar = this.a[i];
        if (huaVar != null) {
            this.r[i] = this.n;
            huaVar.i(null);
            huaVar.setLeftDrawable((Drawable) null);
            huaVar.setDrawablePadding(nm.M(4.0f));
            byte b = this.n;
            mta mtaVar = this.w;
            if (b == 1) {
                Drawable mutate = getContext().getDrawable(2131231262).mutate();
                mutate.setColorFilter(new PorterDuffColorFilter(mtaVar.s0, PorterDuff.Mode.SRC_IN));
                huaVar.i(new InsetDrawable(mutate, -nm.M(7.0f), 0, -nm.M(7.0f), 0));
                huaVar.setRightDrawableTopPadding(-nm.M(1.0f));
                huaVar.setDrawablePadding(nm.M(6.0f));
            } else if (b != 2 && b != 3) {
            } else {
                Context context = getContext();
                if (this.n == 2) {
                    i2 = 2131230879;
                } else {
                    i2 = 2131230878;
                }
                Drawable mutate2 = context.getDrawable(i2).mutate();
                mutate2.setColorFilter(new PorterDuffColorFilter(mtaVar.s0, PorterDuff.Mode.SRC_IN));
                if (this.n == 2) {
                    huaVar.i(mutate2);
                    huaVar.setRightDrawableTopPadding(nm.M(1.0f));
                    return;
                }
                huaVar.setLeftDrawable(mutate2);
                huaVar.setLeftDrawableTopPadding(nm.M(1.0f));
            }
        }
    }

    public final hua b() {
        hua huaVar = new hua(getContext());
        huaVar.setGravity(17);
        huaVar.setTextSize(14);
        huaVar.setTextColor(this.w.t0);
        addView(huaVar, nqh.e(-2, -2, 51));
        return huaVar;
    }

    public final void c(int i) {
        hua[] huaVarArr = this.a;
        if (huaVarArr[i] != null) {
            return;
        }
        hua huaVar = new hua(getContext());
        huaVar.setGravity(17);
        huaVar.setTypeface(nm.o());
        huaVar.setTextSize(17);
        mta mtaVar = this.w;
        huaVar.setTextColor(mtaVar.s0);
        huaVar.setEmojiColor(mtaVar.s0);
        huaVar.setDrawablePadding(nm.M(4.0f));
        huaVar.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
        huaVar.setRightDrawableTopPadding(-nm.M(1.0f));
        huaVarArr[i] = huaVar;
        if (this.n != 0) {
            a(i);
        }
        addView(huaVar, 0, nqh.e(-2, -2, 51));
    }

    public final void e(CharSequence charSequence) {
        this.d = charSequence;
        hua huaVar = this.c;
        int i = 8;
        if (huaVar != null) {
            huaVar.animate().cancel();
            this.c.setVisibility(8);
        }
        hua huaVar2 = this.b;
        if (huaVar2 == null) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            huaVar2 = b();
            this.b = huaVar2;
        }
        huaVar2.animate().cancel();
        this.b.setAlpha(1.0f);
        this.b.setTranslationY(0.0f);
        this.b.k(charSequence);
        hua huaVar3 = this.b;
        if (!TextUtils.isEmpty(charSequence)) {
            i = 0;
        }
        huaVar3.setVisibility(i);
        requestLayout();
    }

    public final void f(CharSequence charSequence, boolean z, long j, h63 h63Var) {
        int M;
        c(0);
        c(1);
        hua[] huaVarArr = this.a;
        hua huaVar = huaVarArr[0];
        hua huaVar2 = huaVarArr[1];
        huaVarArr[0] = huaVar2;
        huaVarArr[1] = huaVar;
        int[] iArr = this.r;
        int i = iArr[0];
        iArr[0] = iArr[1];
        iArr[1] = i;
        huaVar2.animate().cancel();
        huaVar2.k(charSequence);
        huaVar2.setVisibility(0);
        huaVar2.setAlpha(0.0f);
        int M2 = nm.M(16.0f);
        if (!z) {
            M2 = -M2;
        }
        huaVar2.setTranslationY(M2);
        huaVar2.animate().alpha(1.0f).translationY(0.0f).setDuration(j).setInterpolator(h63Var).start();
        huaVar.animate().cancel();
        ViewPropertyAnimator alpha = huaVar.animate().alpha(0.0f);
        if (z) {
            M = -nm.M(16.0f);
        } else {
            M = nm.M(16.0f);
        }
        alpha.translationY(M).setDuration(j).setInterpolator(h63Var).withEndAction(new kta(huaVar, (byte) 1)).start();
        requestLayout();
    }

    public final void g() {
        mta mtaVar;
        Drawable rightDrawable;
        int i = 0;
        while (true) {
            hua[] huaVarArr = this.a;
            int length = huaVarArr.length;
            mtaVar = this.w;
            if (i >= length) {
                break;
            }
            hua huaVar = huaVarArr[i];
            if (huaVar != null) {
                huaVar.setTextColor(mtaVar.s0);
                huaVar.setEmojiColor(mtaVar.s0);
                int i2 = this.r[i];
                if (i2 != 0) {
                    if (i2 == 3) {
                        rightDrawable = huaVar.getLeftDrawable();
                    } else {
                        rightDrawable = huaVar.getRightDrawable();
                    }
                    if (rightDrawable != null) {
                        rightDrawable.setColorFilter(new PorterDuffColorFilter(mtaVar.s0, PorterDuff.Mode.SRC_IN));
                    }
                }
            }
            i++;
        }
        hua huaVar2 = this.b;
        if (huaVar2 != null) {
            huaVar2.setTextColor(mtaVar.t0);
        }
        hua huaVar3 = this.c;
        if (huaVar3 != null) {
            huaVar3.setTextColor(mtaVar.t0);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        int textHeight;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        hua huaVar = this.b;
        if (huaVar != null && huaVar.getVisibility() != 8) {
            z2 = true;
        } else {
            z2 = false;
        }
        hua[] huaVarArr = this.a;
        for (hua huaVar2 : huaVarArr) {
            if (huaVar2 != null && huaVar2.getVisibility() != 8) {
                if (z2) {
                    textHeight = nm.M(5.0f) + (((i6 / 2) - huaVar2.getTextHeight()) / 2);
                } else {
                    textHeight = (i6 - huaVar2.getTextHeight()) / 2;
                }
                int measuredWidth = huaVar2.getMeasuredWidth();
                int max = Math.max(this.e, Math.min((i5 - measuredWidth) / 2, (i5 - this.f) - measuredWidth));
                int paddingTop = textHeight - huaVar2.getPaddingTop();
                huaVar2.layout(max, paddingTop, huaVar2.getMeasuredWidth() + max, huaVar2.getMeasuredHeight() + paddingTop);
            }
        }
        if (z2) {
            hua[] huaVarArr2 = {this.b, this.c};
            for (int i7 = 0; i7 < 2; i7++) {
                hua huaVar3 = huaVarArr2[i7];
                if (huaVar3 != null && huaVar3.getVisibility() != 8) {
                    int i8 = i6 / 2;
                    int textHeight2 = (((i8 - huaVar3.getTextHeight()) / 2) + i8) - nm.M(2.0f);
                    int measuredWidth2 = huaVar3.getMeasuredWidth();
                    int max2 = Math.max(this.e, Math.min((i5 - measuredWidth2) / 2, (i5 - this.f) - measuredWidth2));
                    huaVar3.layout(max2, textHeight2, huaVar3.getMeasuredWidth() + max2, huaVar3.getTextHeight() + textHeight2);
                }
            }
        }
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt != huaVarArr[0] && childAt != huaVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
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
        hua[] huaVarArr = this.a;
        for (hua huaVar : huaVarArr) {
            if (huaVar != null && huaVar.getVisibility() != 8) {
                d(huaVar, max, huaVar.getPaddingBottom() + huaVar.getPaddingTop() + nm.M(24.0f));
            }
        }
        hua huaVar2 = this.b;
        if (huaVar2 != null && huaVar2.getVisibility() != 8) {
            d(this.b, max, nm.M(20.0f));
        }
        hua huaVar3 = this.c;
        if (huaVar3 != null && huaVar3.getVisibility() != 8) {
            d(this.c, max, nm.M(20.0f));
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != huaVarArr[0] && childAt != huaVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
                measureChildWithMargins(childAt, i, 0, i2, 0);
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        hua huaVar = this.a[0];
        if (this.h != null && huaVar != null && huaVar.getVisibility() == 0) {
            float x = getX() + motionEvent.getX();
            float y = motionEvent.getY();
            mta mtaVar = this.w;
            if (x >= mta.p(mtaVar) && x <= mta.q(mtaVar) && y >= 0.0f && y <= getHeight()) {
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
