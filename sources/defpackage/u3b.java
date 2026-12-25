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
public final class u3b extends FrameLayout {
    public final q4b[] a;
    public q4b b;
    public q4b c;
    public CharSequence d;
    public int e;
    public int f;
    public Runnable h;
    public byte n;
    public final int[] r;
    public boolean s;
    public final v3b w;

    public u3b(v3b v3bVar, Context context) {
        super(context);
        this.w = v3bVar;
        this.a = new q4b[2];
        this.r = new int[2];
        setClipChildren(false);
    }

    public static void d(q4b q4bVar, int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE);
        q4bVar.forceLayout();
        q4bVar.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), makeMeasureSpec);
        int min = Math.min(i, q4bVar.getPaddingRight() + q4bVar.getSideDrawablesSize() + q4bVar.getTextWidth() + q4bVar.getPaddingLeft());
        if (min != q4bVar.getMeasuredWidth()) {
            q4bVar.measure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), makeMeasureSpec);
        }
    }

    public final void a(int i) {
        int i2;
        q4b q4bVar = this.a[i];
        if (q4bVar != null) {
            this.r[i] = this.n;
            q4bVar.i(null);
            q4bVar.setLeftDrawable((Drawable) null);
            q4bVar.setDrawablePadding(cn.M(4.0f));
            byte b = this.n;
            v3b v3bVar = this.w;
            if (b == 1) {
                Drawable mutate = getContext().getDrawable(2131231262).mutate();
                mutate.setColorFilter(new PorterDuffColorFilter(v3bVar.s0, PorterDuff.Mode.SRC_IN));
                q4bVar.i(new InsetDrawable(mutate, -cn.M(7.0f), 0, -cn.M(7.0f), 0));
                q4bVar.setRightDrawableTopPadding(-cn.M(1.0f));
                q4bVar.setDrawablePadding(cn.M(6.0f));
            } else if (b != 2 && b != 3) {
            } else {
                Context context = getContext();
                if (this.n == 2) {
                    i2 = 2131230879;
                } else {
                    i2 = 2131230878;
                }
                Drawable mutate2 = context.getDrawable(i2).mutate();
                mutate2.setColorFilter(new PorterDuffColorFilter(v3bVar.s0, PorterDuff.Mode.SRC_IN));
                if (this.n == 2) {
                    q4bVar.i(mutate2);
                    q4bVar.setRightDrawableTopPadding(cn.M(1.0f));
                    return;
                }
                q4bVar.setLeftDrawable(mutate2);
                q4bVar.setLeftDrawableTopPadding(cn.M(1.0f));
            }
        }
    }

    public final q4b b() {
        q4b q4bVar = new q4b(getContext());
        q4bVar.setGravity(17);
        q4bVar.setTextSize(14);
        q4bVar.setTextColor(this.w.t0);
        addView(q4bVar, eff.e(-2, -2, 51));
        return q4bVar;
    }

    public final void c(int i) {
        q4b[] q4bVarArr = this.a;
        if (q4bVarArr[i] != null) {
            return;
        }
        q4b q4bVar = new q4b(getContext());
        q4bVar.setGravity(17);
        q4bVar.setTypeface(cn.o());
        q4bVar.setTextSize(17);
        v3b v3bVar = this.w;
        q4bVar.setTextColor(v3bVar.s0);
        q4bVar.setEmojiColor(v3bVar.s0);
        q4bVar.setDrawablePadding(cn.M(4.0f));
        q4bVar.setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
        q4bVar.setRightDrawableTopPadding(-cn.M(1.0f));
        q4bVarArr[i] = q4bVar;
        if (this.n != 0) {
            a(i);
        }
        addView(q4bVar, 0, eff.e(-2, -2, 51));
    }

    public final void e(CharSequence charSequence) {
        this.d = charSequence;
        q4b q4bVar = this.c;
        int i = 8;
        if (q4bVar != null) {
            q4bVar.animate().cancel();
            this.c.setVisibility(8);
        }
        q4b q4bVar2 = this.b;
        if (q4bVar2 == null) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            q4bVar2 = b();
            this.b = q4bVar2;
        }
        q4bVar2.animate().cancel();
        this.b.setAlpha(1.0f);
        this.b.setTranslationY(0.0f);
        this.b.k(charSequence);
        q4b q4bVar3 = this.b;
        if (!TextUtils.isEmpty(charSequence)) {
            i = 0;
        }
        q4bVar3.setVisibility(i);
        requestLayout();
    }

    public final void f(CharSequence charSequence, boolean z, long j, k93 k93Var) {
        int M;
        c(0);
        c(1);
        q4b[] q4bVarArr = this.a;
        q4b q4bVar = q4bVarArr[0];
        q4b q4bVar2 = q4bVarArr[1];
        q4bVarArr[0] = q4bVar2;
        q4bVarArr[1] = q4bVar;
        int[] iArr = this.r;
        int i = iArr[0];
        iArr[0] = iArr[1];
        iArr[1] = i;
        q4bVar2.animate().cancel();
        q4bVar2.k(charSequence);
        q4bVar2.setVisibility(0);
        q4bVar2.setAlpha(0.0f);
        int M2 = cn.M(16.0f);
        if (!z) {
            M2 = -M2;
        }
        q4bVar2.setTranslationY(M2);
        q4bVar2.animate().alpha(1.0f).translationY(0.0f).setDuration(j).setInterpolator(k93Var).start();
        q4bVar.animate().cancel();
        ViewPropertyAnimator alpha = q4bVar.animate().alpha(0.0f);
        if (z) {
            M = -cn.M(16.0f);
        } else {
            M = cn.M(16.0f);
        }
        alpha.translationY(M).setDuration(j).setInterpolator(k93Var).withEndAction(new t3b(q4bVar, (byte) 1)).start();
        requestLayout();
    }

    public final void g() {
        v3b v3bVar;
        Drawable rightDrawable;
        int i = 0;
        while (true) {
            q4b[] q4bVarArr = this.a;
            int length = q4bVarArr.length;
            v3bVar = this.w;
            if (i >= length) {
                break;
            }
            q4b q4bVar = q4bVarArr[i];
            if (q4bVar != null) {
                q4bVar.setTextColor(v3bVar.s0);
                q4bVar.setEmojiColor(v3bVar.s0);
                int i2 = this.r[i];
                if (i2 != 0) {
                    if (i2 == 3) {
                        rightDrawable = q4bVar.getLeftDrawable();
                    } else {
                        rightDrawable = q4bVar.getRightDrawable();
                    }
                    if (rightDrawable != null) {
                        rightDrawable.setColorFilter(new PorterDuffColorFilter(v3bVar.s0, PorterDuff.Mode.SRC_IN));
                    }
                }
            }
            i++;
        }
        q4b q4bVar2 = this.b;
        if (q4bVar2 != null) {
            q4bVar2.setTextColor(v3bVar.t0);
        }
        q4b q4bVar3 = this.c;
        if (q4bVar3 != null) {
            q4bVar3.setTextColor(v3bVar.t0);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        int textHeight;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        q4b q4bVar = this.b;
        if (q4bVar != null && q4bVar.getVisibility() != 8) {
            z2 = true;
        } else {
            z2 = false;
        }
        q4b[] q4bVarArr = this.a;
        for (q4b q4bVar2 : q4bVarArr) {
            if (q4bVar2 != null && q4bVar2.getVisibility() != 8) {
                if (z2) {
                    textHeight = cn.M(5.0f) + (((i6 / 2) - q4bVar2.getTextHeight()) / 2);
                } else {
                    textHeight = (i6 - q4bVar2.getTextHeight()) / 2;
                }
                int measuredWidth = q4bVar2.getMeasuredWidth();
                int max = Math.max(this.e, Math.min((i5 - measuredWidth) / 2, (i5 - this.f) - measuredWidth));
                int paddingTop = textHeight - q4bVar2.getPaddingTop();
                q4bVar2.layout(max, paddingTop, q4bVar2.getMeasuredWidth() + max, q4bVar2.getMeasuredHeight() + paddingTop);
            }
        }
        if (z2) {
            q4b[] q4bVarArr2 = {this.b, this.c};
            for (int i7 = 0; i7 < 2; i7++) {
                q4b q4bVar3 = q4bVarArr2[i7];
                if (q4bVar3 != null && q4bVar3.getVisibility() != 8) {
                    int i8 = i6 / 2;
                    int textHeight2 = (((i8 - q4bVar3.getTextHeight()) / 2) + i8) - cn.M(2.0f);
                    int measuredWidth2 = q4bVar3.getMeasuredWidth();
                    int max2 = Math.max(this.e, Math.min((i5 - measuredWidth2) / 2, (i5 - this.f) - measuredWidth2));
                    q4bVar3.layout(max2, textHeight2, q4bVar3.getMeasuredWidth() + max2, q4bVar3.getTextHeight() + textHeight2);
                }
            }
        }
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt != q4bVarArr[0] && childAt != q4bVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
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
        q4b[] q4bVarArr = this.a;
        for (q4b q4bVar : q4bVarArr) {
            if (q4bVar != null && q4bVar.getVisibility() != 8) {
                d(q4bVar, max, q4bVar.getPaddingBottom() + q4bVar.getPaddingTop() + cn.M(24.0f));
            }
        }
        q4b q4bVar2 = this.b;
        if (q4bVar2 != null && q4bVar2.getVisibility() != 8) {
            d(this.b, max, cn.M(20.0f));
        }
        q4b q4bVar3 = this.c;
        if (q4bVar3 != null && q4bVar3.getVisibility() != 8) {
            d(this.c, max, cn.M(20.0f));
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != q4bVarArr[0] && childAt != q4bVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
                measureChildWithMargins(childAt, i, 0, i2, 0);
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        q4b q4bVar = this.a[0];
        if (this.h != null && q4bVar != null && q4bVar.getVisibility() == 0) {
            float x = getX() + motionEvent.getX();
            float y = motionEvent.getY();
            v3b v3bVar = this.w;
            if (x >= v3b.p(v3bVar) && x <= v3b.q(v3bVar) && y >= 0.0f && y <= getHeight()) {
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
