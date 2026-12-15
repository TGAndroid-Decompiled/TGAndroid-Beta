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
public final class bva extends FrameLayout {
    public final wva[] a;
    public wva b;
    public wva c;
    public CharSequence d;
    public int e;
    public int f;
    public Runnable h;
    public byte n;
    public final int[] r;
    public boolean s;
    public final cva w;

    public bva(cva cvaVar, Context context) {
        super(context);
        this.w = cvaVar;
        this.a = new wva[2];
        this.r = new int[2];
        setClipChildren(false);
    }

    public static void d(wva wvaVar, int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE);
        wvaVar.forceLayout();
        wvaVar.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), makeMeasureSpec);
        int min = Math.min(i, wvaVar.getPaddingRight() + wvaVar.getSideDrawablesSize() + wvaVar.getTextWidth() + wvaVar.getPaddingLeft());
        if (min != wvaVar.getMeasuredWidth()) {
            wvaVar.measure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), makeMeasureSpec);
        }
    }

    public final void a(int i) {
        int i2;
        wva wvaVar = this.a[i];
        if (wvaVar != null) {
            this.r[i] = this.n;
            wvaVar.i(null);
            wvaVar.setLeftDrawable((Drawable) null);
            wvaVar.setDrawablePadding(bm.M(4.0f));
            byte b = this.n;
            cva cvaVar = this.w;
            if (b == 1) {
                Drawable mutate = getContext().getDrawable(2131231259).mutate();
                mutate.setColorFilter(new PorterDuffColorFilter(cvaVar.p0, PorterDuff.Mode.SRC_IN));
                wvaVar.i(new InsetDrawable(mutate, -bm.M(7.0f), 0, -bm.M(7.0f), 0));
                wvaVar.setRightDrawableTopPadding(-bm.M(1.0f));
                wvaVar.setDrawablePadding(bm.M(6.0f));
            } else if (b != 2 && b != 3) {
            } else {
                Context context = getContext();
                if (this.n == 2) {
                    i2 = 2131230878;
                } else {
                    i2 = 2131230877;
                }
                Drawable mutate2 = context.getDrawable(i2).mutate();
                mutate2.setColorFilter(new PorterDuffColorFilter(cvaVar.p0, PorterDuff.Mode.SRC_IN));
                if (this.n == 2) {
                    wvaVar.i(mutate2);
                    wvaVar.setRightDrawableTopPadding(bm.M(1.0f));
                    return;
                }
                wvaVar.setLeftDrawable(mutate2);
                wvaVar.setLeftDrawableTopPadding(bm.M(1.0f));
            }
        }
    }

    public final wva b() {
        wva wvaVar = new wva(getContext());
        wvaVar.setGravity(17);
        wvaVar.setTextSize(14);
        wvaVar.setTextColor(this.w.q0);
        addView(wvaVar, j3f.e(-2, -2, 51));
        return wvaVar;
    }

    public final void c(int i) {
        wva[] wvaVarArr = this.a;
        if (wvaVarArr[i] != null) {
            return;
        }
        wva wvaVar = new wva(getContext());
        wvaVar.setGravity(17);
        wvaVar.setTypeface(bm.o());
        wvaVar.setTextSize(17);
        cva cvaVar = this.w;
        wvaVar.setTextColor(cvaVar.p0);
        wvaVar.setEmojiColor(cvaVar.p0);
        wvaVar.setDrawablePadding(bm.M(4.0f));
        wvaVar.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        wvaVar.setRightDrawableTopPadding(-bm.M(1.0f));
        wvaVarArr[i] = wvaVar;
        if (this.n != 0) {
            a(i);
        }
        addView(wvaVar, 0, j3f.e(-2, -2, 51));
    }

    public final void e(CharSequence charSequence) {
        this.d = charSequence;
        wva wvaVar = this.c;
        int i = 8;
        if (wvaVar != null) {
            wvaVar.animate().cancel();
            this.c.setVisibility(8);
        }
        wva wvaVar2 = this.b;
        if (wvaVar2 == null) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            wvaVar2 = b();
            this.b = wvaVar2;
        }
        wvaVar2.animate().cancel();
        this.b.setAlpha(1.0f);
        this.b.setTranslationY(0.0f);
        this.b.k(charSequence);
        wva wvaVar3 = this.b;
        if (!TextUtils.isEmpty(charSequence)) {
            i = 0;
        }
        wvaVar3.setVisibility(i);
        requestLayout();
    }

    public final void f(CharSequence charSequence, boolean z, long j, f73 f73Var) {
        int M;
        c(0);
        c(1);
        wva[] wvaVarArr = this.a;
        wva wvaVar = wvaVarArr[0];
        wva wvaVar2 = wvaVarArr[1];
        wvaVarArr[0] = wvaVar2;
        wvaVarArr[1] = wvaVar;
        int[] iArr = this.r;
        int i = iArr[0];
        iArr[0] = iArr[1];
        iArr[1] = i;
        wvaVar2.animate().cancel();
        wvaVar2.k(charSequence);
        wvaVar2.setVisibility(0);
        wvaVar2.setAlpha(0.0f);
        int M2 = bm.M(16.0f);
        if (!z) {
            M2 = -M2;
        }
        wvaVar2.setTranslationY(M2);
        wvaVar2.animate().alpha(1.0f).translationY(0.0f).setDuration(j).setInterpolator(f73Var).start();
        wvaVar.animate().cancel();
        ViewPropertyAnimator alpha = wvaVar.animate().alpha(0.0f);
        if (z) {
            M = -bm.M(16.0f);
        } else {
            M = bm.M(16.0f);
        }
        alpha.translationY(M).setDuration(j).setInterpolator(f73Var).withEndAction(new ava(wvaVar, (byte) 1)).start();
        requestLayout();
    }

    public final void g() {
        cva cvaVar;
        Drawable rightDrawable;
        int i = 0;
        while (true) {
            wva[] wvaVarArr = this.a;
            int length = wvaVarArr.length;
            cvaVar = this.w;
            if (i >= length) {
                break;
            }
            wva wvaVar = wvaVarArr[i];
            if (wvaVar != null) {
                wvaVar.setTextColor(cvaVar.p0);
                wvaVar.setEmojiColor(cvaVar.p0);
                int i2 = this.r[i];
                if (i2 != 0) {
                    if (i2 == 3) {
                        rightDrawable = wvaVar.getLeftDrawable();
                    } else {
                        rightDrawable = wvaVar.getRightDrawable();
                    }
                    if (rightDrawable != null) {
                        rightDrawable.setColorFilter(new PorterDuffColorFilter(cvaVar.p0, PorterDuff.Mode.SRC_IN));
                    }
                }
            }
            i++;
        }
        wva wvaVar2 = this.b;
        if (wvaVar2 != null) {
            wvaVar2.setTextColor(cvaVar.q0);
        }
        wva wvaVar3 = this.c;
        if (wvaVar3 != null) {
            wvaVar3.setTextColor(cvaVar.q0);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        int textHeight;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        wva wvaVar = this.b;
        if (wvaVar != null && wvaVar.getVisibility() != 8) {
            z2 = true;
        } else {
            z2 = false;
        }
        wva[] wvaVarArr = this.a;
        for (wva wvaVar2 : wvaVarArr) {
            if (wvaVar2 != null && wvaVar2.getVisibility() != 8) {
                if (z2) {
                    textHeight = bm.M(5.0f) + (((i6 / 2) - wvaVar2.getTextHeight()) / 2);
                } else {
                    textHeight = (i6 - wvaVar2.getTextHeight()) / 2;
                }
                int measuredWidth = wvaVar2.getMeasuredWidth();
                int max = Math.max(this.e, Math.min((i5 - measuredWidth) / 2, (i5 - this.f) - measuredWidth));
                int paddingTop = textHeight - wvaVar2.getPaddingTop();
                wvaVar2.layout(max, paddingTop, wvaVar2.getMeasuredWidth() + max, wvaVar2.getMeasuredHeight() + paddingTop);
            }
        }
        if (z2) {
            wva[] wvaVarArr2 = {this.b, this.c};
            for (int i7 = 0; i7 < 2; i7++) {
                wva wvaVar3 = wvaVarArr2[i7];
                if (wvaVar3 != null && wvaVar3.getVisibility() != 8) {
                    int i8 = i6 / 2;
                    int textHeight2 = (((i8 - wvaVar3.getTextHeight()) / 2) + i8) - bm.M(2.0f);
                    int measuredWidth2 = wvaVar3.getMeasuredWidth();
                    int max2 = Math.max(this.e, Math.min((i5 - measuredWidth2) / 2, (i5 - this.f) - measuredWidth2));
                    wvaVar3.layout(max2, textHeight2, wvaVar3.getMeasuredWidth() + max2, wvaVar3.getTextHeight() + textHeight2);
                }
            }
        }
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt != wvaVarArr[0] && childAt != wvaVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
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
        wva[] wvaVarArr = this.a;
        for (wva wvaVar : wvaVarArr) {
            if (wvaVar != null && wvaVar.getVisibility() != 8) {
                d(wvaVar, max, wvaVar.getPaddingBottom() + wvaVar.getPaddingTop() + bm.M(24.0f));
            }
        }
        wva wvaVar2 = this.b;
        if (wvaVar2 != null && wvaVar2.getVisibility() != 8) {
            d(this.b, max, bm.M(20.0f));
        }
        wva wvaVar3 = this.c;
        if (wvaVar3 != null && wvaVar3.getVisibility() != 8) {
            d(this.c, max, bm.M(20.0f));
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != wvaVarArr[0] && childAt != wvaVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
                measureChildWithMargins(childAt, i, 0, i2, 0);
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        wva wvaVar = this.a[0];
        if (this.h != null && wvaVar != null && wvaVar.getVisibility() == 0) {
            float x = getX() + motionEvent.getX();
            float y = motionEvent.getY();
            cva cvaVar = this.w;
            if (x >= cva.n(cvaVar) && x <= cva.o(cvaVar) && y >= 0.0f && y <= getHeight()) {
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
