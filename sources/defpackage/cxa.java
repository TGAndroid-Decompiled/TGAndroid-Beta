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
public final class cxa extends FrameLayout {
    public final xxa[] a;
    public xxa b;
    public xxa c;
    public CharSequence d;
    public int e;
    public int f;
    public Runnable h;
    public byte n;
    public final int[] r;
    public boolean s;
    public final dxa w;

    public cxa(dxa dxaVar, Context context) {
        super(context);
        this.w = dxaVar;
        this.a = new xxa[2];
        this.r = new int[2];
        setClipChildren(false);
    }

    public static void d(xxa xxaVar, int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE);
        xxaVar.forceLayout();
        xxaVar.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), makeMeasureSpec);
        int min = Math.min(i, xxaVar.getPaddingRight() + xxaVar.getSideDrawablesSize() + xxaVar.getTextWidth() + xxaVar.getPaddingLeft());
        if (min != xxaVar.getMeasuredWidth()) {
            xxaVar.measure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), makeMeasureSpec);
        }
    }

    public final void a(int i) {
        int i2;
        xxa xxaVar = this.a[i];
        if (xxaVar != null) {
            this.r[i] = this.n;
            xxaVar.i(null);
            xxaVar.setLeftDrawable((Drawable) null);
            xxaVar.setDrawablePadding(bm.M(4.0f));
            byte b = this.n;
            dxa dxaVar = this.w;
            if (b == 1) {
                Drawable mutate = getContext().getDrawable(2131231261).mutate();
                mutate.setColorFilter(new PorterDuffColorFilter(dxaVar.p0, PorterDuff.Mode.SRC_IN));
                xxaVar.i(new InsetDrawable(mutate, -bm.M(7.0f), 0, -bm.M(7.0f), 0));
                xxaVar.setRightDrawableTopPadding(-bm.M(1.0f));
                xxaVar.setDrawablePadding(bm.M(6.0f));
            } else if (b != 2 && b != 3) {
            } else {
                Context context = getContext();
                if (this.n == 2) {
                    i2 = 2131230878;
                } else {
                    i2 = 2131230877;
                }
                Drawable mutate2 = context.getDrawable(i2).mutate();
                mutate2.setColorFilter(new PorterDuffColorFilter(dxaVar.p0, PorterDuff.Mode.SRC_IN));
                if (this.n == 2) {
                    xxaVar.i(mutate2);
                    xxaVar.setRightDrawableTopPadding(bm.M(1.0f));
                    return;
                }
                xxaVar.setLeftDrawable(mutate2);
                xxaVar.setLeftDrawableTopPadding(bm.M(1.0f));
            }
        }
    }

    public final xxa b() {
        xxa xxaVar = new xxa(getContext());
        xxaVar.setGravity(17);
        xxaVar.setTextSize(14);
        xxaVar.setTextColor(this.w.q0);
        addView(xxaVar, o6f.e(-2, -2, 51));
        return xxaVar;
    }

    public final void c(int i) {
        xxa[] xxaVarArr = this.a;
        if (xxaVarArr[i] != null) {
            return;
        }
        xxa xxaVar = new xxa(getContext());
        xxaVar.setGravity(17);
        xxaVar.setTypeface(bm.o());
        xxaVar.setTextSize(17);
        dxa dxaVar = this.w;
        xxaVar.setTextColor(dxaVar.p0);
        xxaVar.setEmojiColor(dxaVar.p0);
        xxaVar.setDrawablePadding(bm.M(4.0f));
        xxaVar.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        xxaVar.setRightDrawableTopPadding(-bm.M(1.0f));
        xxaVarArr[i] = xxaVar;
        if (this.n != 0) {
            a(i);
        }
        addView(xxaVar, 0, o6f.e(-2, -2, 51));
    }

    public final void e(CharSequence charSequence) {
        this.d = charSequence;
        xxa xxaVar = this.c;
        int i = 8;
        if (xxaVar != null) {
            xxaVar.animate().cancel();
            this.c.setVisibility(8);
        }
        xxa xxaVar2 = this.b;
        if (xxaVar2 == null) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            xxaVar2 = b();
            this.b = xxaVar2;
        }
        xxaVar2.animate().cancel();
        this.b.setAlpha(1.0f);
        this.b.setTranslationY(0.0f);
        this.b.k(charSequence);
        xxa xxaVar3 = this.b;
        if (!TextUtils.isEmpty(charSequence)) {
            i = 0;
        }
        xxaVar3.setVisibility(i);
        requestLayout();
    }

    public final void f(CharSequence charSequence, boolean z, long j, a73 a73Var) {
        int M;
        c(0);
        c(1);
        xxa[] xxaVarArr = this.a;
        xxa xxaVar = xxaVarArr[0];
        xxa xxaVar2 = xxaVarArr[1];
        xxaVarArr[0] = xxaVar2;
        xxaVarArr[1] = xxaVar;
        int[] iArr = this.r;
        int i = iArr[0];
        iArr[0] = iArr[1];
        iArr[1] = i;
        xxaVar2.animate().cancel();
        xxaVar2.k(charSequence);
        xxaVar2.setVisibility(0);
        xxaVar2.setAlpha(0.0f);
        int M2 = bm.M(16.0f);
        if (!z) {
            M2 = -M2;
        }
        xxaVar2.setTranslationY(M2);
        xxaVar2.animate().alpha(1.0f).translationY(0.0f).setDuration(j).setInterpolator(a73Var).start();
        xxaVar.animate().cancel();
        ViewPropertyAnimator alpha = xxaVar.animate().alpha(0.0f);
        if (z) {
            M = -bm.M(16.0f);
        } else {
            M = bm.M(16.0f);
        }
        alpha.translationY(M).setDuration(j).setInterpolator(a73Var).withEndAction(new bxa(xxaVar, (byte) 1)).start();
        requestLayout();
    }

    public final void g() {
        dxa dxaVar;
        Drawable rightDrawable;
        int i = 0;
        while (true) {
            xxa[] xxaVarArr = this.a;
            int length = xxaVarArr.length;
            dxaVar = this.w;
            if (i >= length) {
                break;
            }
            xxa xxaVar = xxaVarArr[i];
            if (xxaVar != null) {
                xxaVar.setTextColor(dxaVar.p0);
                xxaVar.setEmojiColor(dxaVar.p0);
                int i2 = this.r[i];
                if (i2 != 0) {
                    if (i2 == 3) {
                        rightDrawable = xxaVar.getLeftDrawable();
                    } else {
                        rightDrawable = xxaVar.getRightDrawable();
                    }
                    if (rightDrawable != null) {
                        rightDrawable.setColorFilter(new PorterDuffColorFilter(dxaVar.p0, PorterDuff.Mode.SRC_IN));
                    }
                }
            }
            i++;
        }
        xxa xxaVar2 = this.b;
        if (xxaVar2 != null) {
            xxaVar2.setTextColor(dxaVar.q0);
        }
        xxa xxaVar3 = this.c;
        if (xxaVar3 != null) {
            xxaVar3.setTextColor(dxaVar.q0);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        int textHeight;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        xxa xxaVar = this.b;
        if (xxaVar != null && xxaVar.getVisibility() != 8) {
            z2 = true;
        } else {
            z2 = false;
        }
        xxa[] xxaVarArr = this.a;
        for (xxa xxaVar2 : xxaVarArr) {
            if (xxaVar2 != null && xxaVar2.getVisibility() != 8) {
                if (z2) {
                    textHeight = bm.M(5.0f) + (((i6 / 2) - xxaVar2.getTextHeight()) / 2);
                } else {
                    textHeight = (i6 - xxaVar2.getTextHeight()) / 2;
                }
                int measuredWidth = xxaVar2.getMeasuredWidth();
                int max = Math.max(this.e, Math.min((i5 - measuredWidth) / 2, (i5 - this.f) - measuredWidth));
                int paddingTop = textHeight - xxaVar2.getPaddingTop();
                xxaVar2.layout(max, paddingTop, xxaVar2.getMeasuredWidth() + max, xxaVar2.getMeasuredHeight() + paddingTop);
            }
        }
        if (z2) {
            xxa[] xxaVarArr2 = {this.b, this.c};
            for (int i7 = 0; i7 < 2; i7++) {
                xxa xxaVar3 = xxaVarArr2[i7];
                if (xxaVar3 != null && xxaVar3.getVisibility() != 8) {
                    int i8 = i6 / 2;
                    int textHeight2 = (((i8 - xxaVar3.getTextHeight()) / 2) + i8) - bm.M(2.0f);
                    int measuredWidth2 = xxaVar3.getMeasuredWidth();
                    int max2 = Math.max(this.e, Math.min((i5 - measuredWidth2) / 2, (i5 - this.f) - measuredWidth2));
                    xxaVar3.layout(max2, textHeight2, xxaVar3.getMeasuredWidth() + max2, xxaVar3.getTextHeight() + textHeight2);
                }
            }
        }
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt != xxaVarArr[0] && childAt != xxaVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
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
        xxa[] xxaVarArr = this.a;
        for (xxa xxaVar : xxaVarArr) {
            if (xxaVar != null && xxaVar.getVisibility() != 8) {
                d(xxaVar, max, xxaVar.getPaddingBottom() + xxaVar.getPaddingTop() + bm.M(24.0f));
            }
        }
        xxa xxaVar2 = this.b;
        if (xxaVar2 != null && xxaVar2.getVisibility() != 8) {
            d(this.b, max, bm.M(20.0f));
        }
        xxa xxaVar3 = this.c;
        if (xxaVar3 != null && xxaVar3.getVisibility() != 8) {
            d(this.c, max, bm.M(20.0f));
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != xxaVarArr[0] && childAt != xxaVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
                measureChildWithMargins(childAt, i, 0, i2, 0);
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        xxa xxaVar = this.a[0];
        if (this.h != null && xxaVar != null && xxaVar.getVisibility() == 0) {
            float x = getX() + motionEvent.getX();
            float y = motionEvent.getY();
            dxa dxaVar = this.w;
            if (x >= dxa.n(dxaVar) && x <= dxa.o(dxaVar) && y >= 0.0f && y <= getHeight()) {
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
