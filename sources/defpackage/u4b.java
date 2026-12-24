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
public final class u4b extends FrameLayout {
    public final p5b[] a;
    public p5b b;
    public p5b c;
    public CharSequence d;
    public int e;
    public int f;
    public Runnable h;
    public byte n;
    public final int[] r;
    public boolean s;
    public final v4b w;

    public u4b(v4b v4bVar, Context context) {
        super(context);
        this.w = v4bVar;
        this.a = new p5b[2];
        this.r = new int[2];
        setClipChildren(false);
    }

    public static void d(p5b p5bVar, int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE);
        p5bVar.forceLayout();
        p5bVar.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), makeMeasureSpec);
        int min = Math.min(i, p5bVar.getPaddingRight() + p5bVar.getSideDrawablesSize() + p5bVar.getTextWidth() + p5bVar.getPaddingLeft());
        if (min != p5bVar.getMeasuredWidth()) {
            p5bVar.measure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), makeMeasureSpec);
        }
    }

    public final void a(int i) {
        int i2;
        p5b p5bVar = this.a[i];
        if (p5bVar != null) {
            this.r[i] = this.n;
            p5bVar.i(null);
            p5bVar.setLeftDrawable((Drawable) null);
            p5bVar.setDrawablePadding(cn.M(4.0f));
            byte b = this.n;
            v4b v4bVar = this.w;
            if (b == 1) {
                Drawable mutate = getContext().getDrawable(2131231262).mutate();
                mutate.setColorFilter(new PorterDuffColorFilter(v4bVar.s0, PorterDuff.Mode.SRC_IN));
                p5bVar.i(new InsetDrawable(mutate, -cn.M(7.0f), 0, -cn.M(7.0f), 0));
                p5bVar.setRightDrawableTopPadding(-cn.M(1.0f));
                p5bVar.setDrawablePadding(cn.M(6.0f));
            } else if (b != 2 && b != 3) {
            } else {
                Context context = getContext();
                if (this.n == 2) {
                    i2 = 2131230879;
                } else {
                    i2 = 2131230878;
                }
                Drawable mutate2 = context.getDrawable(i2).mutate();
                mutate2.setColorFilter(new PorterDuffColorFilter(v4bVar.s0, PorterDuff.Mode.SRC_IN));
                if (this.n == 2) {
                    p5bVar.i(mutate2);
                    p5bVar.setRightDrawableTopPadding(cn.M(1.0f));
                    return;
                }
                p5bVar.setLeftDrawable(mutate2);
                p5bVar.setLeftDrawableTopPadding(cn.M(1.0f));
            }
        }
    }

    public final p5b b() {
        p5b p5bVar = new p5b(getContext());
        p5bVar.setGravity(17);
        p5bVar.setTextSize(14);
        p5bVar.setTextColor(this.w.t0);
        addView(p5bVar, mgf.e(-2, -2, 51));
        return p5bVar;
    }

    public final void c(int i) {
        p5b[] p5bVarArr = this.a;
        if (p5bVarArr[i] != null) {
            return;
        }
        p5b p5bVar = new p5b(getContext());
        p5bVar.setGravity(17);
        p5bVar.setTypeface(cn.o());
        p5bVar.setTextSize(17);
        v4b v4bVar = this.w;
        p5bVar.setTextColor(v4bVar.s0);
        p5bVar.setEmojiColor(v4bVar.s0);
        p5bVar.setDrawablePadding(cn.M(4.0f));
        p5bVar.setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
        p5bVar.setRightDrawableTopPadding(-cn.M(1.0f));
        p5bVarArr[i] = p5bVar;
        if (this.n != 0) {
            a(i);
        }
        addView(p5bVar, 0, mgf.e(-2, -2, 51));
    }

    public final void e(CharSequence charSequence) {
        this.d = charSequence;
        p5b p5bVar = this.c;
        int i = 8;
        if (p5bVar != null) {
            p5bVar.animate().cancel();
            this.c.setVisibility(8);
        }
        p5b p5bVar2 = this.b;
        if (p5bVar2 == null) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            p5bVar2 = b();
            this.b = p5bVar2;
        }
        p5bVar2.animate().cancel();
        this.b.setAlpha(1.0f);
        this.b.setTranslationY(0.0f);
        this.b.k(charSequence);
        p5b p5bVar3 = this.b;
        if (!TextUtils.isEmpty(charSequence)) {
            i = 0;
        }
        p5bVar3.setVisibility(i);
        requestLayout();
    }

    public final void f(CharSequence charSequence, boolean z, long j, m93 m93Var) {
        int M;
        c(0);
        c(1);
        p5b[] p5bVarArr = this.a;
        p5b p5bVar = p5bVarArr[0];
        p5b p5bVar2 = p5bVarArr[1];
        p5bVarArr[0] = p5bVar2;
        p5bVarArr[1] = p5bVar;
        int[] iArr = this.r;
        int i = iArr[0];
        iArr[0] = iArr[1];
        iArr[1] = i;
        p5bVar2.animate().cancel();
        p5bVar2.k(charSequence);
        p5bVar2.setVisibility(0);
        p5bVar2.setAlpha(0.0f);
        int M2 = cn.M(16.0f);
        if (!z) {
            M2 = -M2;
        }
        p5bVar2.setTranslationY(M2);
        p5bVar2.animate().alpha(1.0f).translationY(0.0f).setDuration(j).setInterpolator(m93Var).start();
        p5bVar.animate().cancel();
        ViewPropertyAnimator alpha = p5bVar.animate().alpha(0.0f);
        if (z) {
            M = -cn.M(16.0f);
        } else {
            M = cn.M(16.0f);
        }
        alpha.translationY(M).setDuration(j).setInterpolator(m93Var).withEndAction(new t4b(p5bVar, (byte) 1)).start();
        requestLayout();
    }

    public final void g() {
        v4b v4bVar;
        Drawable rightDrawable;
        int i = 0;
        while (true) {
            p5b[] p5bVarArr = this.a;
            int length = p5bVarArr.length;
            v4bVar = this.w;
            if (i >= length) {
                break;
            }
            p5b p5bVar = p5bVarArr[i];
            if (p5bVar != null) {
                p5bVar.setTextColor(v4bVar.s0);
                p5bVar.setEmojiColor(v4bVar.s0);
                int i2 = this.r[i];
                if (i2 != 0) {
                    if (i2 == 3) {
                        rightDrawable = p5bVar.getLeftDrawable();
                    } else {
                        rightDrawable = p5bVar.getRightDrawable();
                    }
                    if (rightDrawable != null) {
                        rightDrawable.setColorFilter(new PorterDuffColorFilter(v4bVar.s0, PorterDuff.Mode.SRC_IN));
                    }
                }
            }
            i++;
        }
        p5b p5bVar2 = this.b;
        if (p5bVar2 != null) {
            p5bVar2.setTextColor(v4bVar.t0);
        }
        p5b p5bVar3 = this.c;
        if (p5bVar3 != null) {
            p5bVar3.setTextColor(v4bVar.t0);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        int textHeight;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        p5b p5bVar = this.b;
        if (p5bVar != null && p5bVar.getVisibility() != 8) {
            z2 = true;
        } else {
            z2 = false;
        }
        p5b[] p5bVarArr = this.a;
        for (p5b p5bVar2 : p5bVarArr) {
            if (p5bVar2 != null && p5bVar2.getVisibility() != 8) {
                if (z2) {
                    textHeight = cn.M(5.0f) + (((i6 / 2) - p5bVar2.getTextHeight()) / 2);
                } else {
                    textHeight = (i6 - p5bVar2.getTextHeight()) / 2;
                }
                int measuredWidth = p5bVar2.getMeasuredWidth();
                int max = Math.max(this.e, Math.min((i5 - measuredWidth) / 2, (i5 - this.f) - measuredWidth));
                int paddingTop = textHeight - p5bVar2.getPaddingTop();
                p5bVar2.layout(max, paddingTop, p5bVar2.getMeasuredWidth() + max, p5bVar2.getMeasuredHeight() + paddingTop);
            }
        }
        if (z2) {
            p5b[] p5bVarArr2 = {this.b, this.c};
            for (int i7 = 0; i7 < 2; i7++) {
                p5b p5bVar3 = p5bVarArr2[i7];
                if (p5bVar3 != null && p5bVar3.getVisibility() != 8) {
                    int i8 = i6 / 2;
                    int textHeight2 = (((i8 - p5bVar3.getTextHeight()) / 2) + i8) - cn.M(2.0f);
                    int measuredWidth2 = p5bVar3.getMeasuredWidth();
                    int max2 = Math.max(this.e, Math.min((i5 - measuredWidth2) / 2, (i5 - this.f) - measuredWidth2));
                    p5bVar3.layout(max2, textHeight2, p5bVar3.getMeasuredWidth() + max2, p5bVar3.getTextHeight() + textHeight2);
                }
            }
        }
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt != p5bVarArr[0] && childAt != p5bVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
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
        p5b[] p5bVarArr = this.a;
        for (p5b p5bVar : p5bVarArr) {
            if (p5bVar != null && p5bVar.getVisibility() != 8) {
                d(p5bVar, max, p5bVar.getPaddingBottom() + p5bVar.getPaddingTop() + cn.M(24.0f));
            }
        }
        p5b p5bVar2 = this.b;
        if (p5bVar2 != null && p5bVar2.getVisibility() != 8) {
            d(this.b, max, cn.M(20.0f));
        }
        p5b p5bVar3 = this.c;
        if (p5bVar3 != null && p5bVar3.getVisibility() != 8) {
            d(this.c, max, cn.M(20.0f));
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != p5bVarArr[0] && childAt != p5bVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
                measureChildWithMargins(childAt, i, 0, i2, 0);
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        p5b p5bVar = this.a[0];
        if (this.h != null && p5bVar != null && p5bVar.getVisibility() == 0) {
            float x = getX() + motionEvent.getX();
            float y = motionEvent.getY();
            v4b v4bVar = this.w;
            if (x >= v4b.o(v4bVar) && x <= v4b.p(v4bVar) && y >= 0.0f && y <= getHeight()) {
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
