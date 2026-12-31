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
public final class ooa extends FrameLayout {
    public final kpa[] a;
    public kpa b;
    public kpa c;
    public CharSequence d;
    public int e;
    public int f;
    public Runnable h;
    public byte n;
    public final int[] r;
    public boolean s;
    public final poa w;

    public ooa(poa poaVar, Context context) {
        super(context);
        this.w = poaVar;
        this.a = new kpa[2];
        this.r = new int[2];
        setClipChildren(false);
    }

    public static void d(kpa kpaVar, int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE);
        kpaVar.forceLayout();
        kpaVar.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), makeMeasureSpec);
        int min = Math.min(i, kpaVar.getPaddingRight() + kpaVar.getSideDrawablesSize() + kpaVar.getTextWidth() + kpaVar.getPaddingLeft());
        if (min != kpaVar.getMeasuredWidth()) {
            kpaVar.measure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), makeMeasureSpec);
        }
    }

    public final void a(int i) {
        int i2;
        kpa kpaVar = this.a[i];
        if (kpaVar != null) {
            this.r[i] = this.n;
            kpaVar.i(null);
            kpaVar.setLeftDrawable((Drawable) null);
            kpaVar.setDrawablePadding(pm.M(4.0f));
            byte b = this.n;
            poa poaVar = this.w;
            if (b == 1) {
                Drawable mutate = getContext().getDrawable(2131231262).mutate();
                mutate.setColorFilter(new PorterDuffColorFilter(poaVar.s0, PorterDuff.Mode.SRC_IN));
                kpaVar.i(new InsetDrawable(mutate, -pm.M(7.0f), 0, -pm.M(7.0f), 0));
                kpaVar.setRightDrawableTopPadding(-pm.M(1.0f));
                kpaVar.setDrawablePadding(pm.M(6.0f));
            } else if (b != 2 && b != 3) {
            } else {
                Context context = getContext();
                if (this.n == 2) {
                    i2 = 2131230879;
                } else {
                    i2 = 2131230878;
                }
                Drawable mutate2 = context.getDrawable(i2).mutate();
                mutate2.setColorFilter(new PorterDuffColorFilter(poaVar.s0, PorterDuff.Mode.SRC_IN));
                if (this.n == 2) {
                    kpaVar.i(mutate2);
                    kpaVar.setRightDrawableTopPadding(pm.M(1.0f));
                    return;
                }
                kpaVar.setLeftDrawable(mutate2);
                kpaVar.setLeftDrawableTopPadding(pm.M(1.0f));
            }
        }
    }

    public final kpa b() {
        kpa kpaVar = new kpa(getContext());
        kpaVar.setGravity(17);
        kpaVar.setTextSize(14);
        kpaVar.setTextColor(this.w.t0);
        addView(kpaVar, g2i.e(-2, -2, 51));
        return kpaVar;
    }

    public final void c(int i) {
        kpa[] kpaVarArr = this.a;
        if (kpaVarArr[i] != null) {
            return;
        }
        kpa kpaVar = new kpa(getContext());
        kpaVar.setGravity(17);
        kpaVar.setTypeface(pm.o());
        kpaVar.setTextSize(17);
        poa poaVar = this.w;
        kpaVar.setTextColor(poaVar.s0);
        kpaVar.setEmojiColor(poaVar.s0);
        kpaVar.setDrawablePadding(pm.M(4.0f));
        kpaVar.setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
        kpaVar.setRightDrawableTopPadding(-pm.M(1.0f));
        kpaVarArr[i] = kpaVar;
        if (this.n != 0) {
            a(i);
        }
        addView(kpaVar, 0, g2i.e(-2, -2, 51));
    }

    public final void e(CharSequence charSequence) {
        this.d = charSequence;
        kpa kpaVar = this.c;
        int i = 8;
        if (kpaVar != null) {
            kpaVar.animate().cancel();
            this.c.setVisibility(8);
        }
        kpa kpaVar2 = this.b;
        if (kpaVar2 == null) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            kpaVar2 = b();
            this.b = kpaVar2;
        }
        kpaVar2.animate().cancel();
        this.b.setAlpha(1.0f);
        this.b.setTranslationY(0.0f);
        this.b.k(charSequence);
        kpa kpaVar3 = this.b;
        if (!TextUtils.isEmpty(charSequence)) {
            i = 0;
        }
        kpaVar3.setVisibility(i);
        requestLayout();
    }

    public final void f(CharSequence charSequence, boolean z, long j, t43 t43Var) {
        int M;
        c(0);
        c(1);
        kpa[] kpaVarArr = this.a;
        kpa kpaVar = kpaVarArr[0];
        kpa kpaVar2 = kpaVarArr[1];
        kpaVarArr[0] = kpaVar2;
        kpaVarArr[1] = kpaVar;
        int[] iArr = this.r;
        int i = iArr[0];
        iArr[0] = iArr[1];
        iArr[1] = i;
        kpaVar2.animate().cancel();
        kpaVar2.k(charSequence);
        kpaVar2.setVisibility(0);
        kpaVar2.setAlpha(0.0f);
        int M2 = pm.M(16.0f);
        if (!z) {
            M2 = -M2;
        }
        kpaVar2.setTranslationY(M2);
        kpaVar2.animate().alpha(1.0f).translationY(0.0f).setDuration(j).setInterpolator(t43Var).start();
        kpaVar.animate().cancel();
        ViewPropertyAnimator alpha = kpaVar.animate().alpha(0.0f);
        if (z) {
            M = -pm.M(16.0f);
        } else {
            M = pm.M(16.0f);
        }
        alpha.translationY(M).setDuration(j).setInterpolator(t43Var).withEndAction(new noa(kpaVar, (byte) 1)).start();
        requestLayout();
    }

    public final void g() {
        poa poaVar;
        Drawable rightDrawable;
        int i = 0;
        while (true) {
            kpa[] kpaVarArr = this.a;
            int length = kpaVarArr.length;
            poaVar = this.w;
            if (i >= length) {
                break;
            }
            kpa kpaVar = kpaVarArr[i];
            if (kpaVar != null) {
                kpaVar.setTextColor(poaVar.s0);
                kpaVar.setEmojiColor(poaVar.s0);
                int i2 = this.r[i];
                if (i2 != 0) {
                    if (i2 == 3) {
                        rightDrawable = kpaVar.getLeftDrawable();
                    } else {
                        rightDrawable = kpaVar.getRightDrawable();
                    }
                    if (rightDrawable != null) {
                        rightDrawable.setColorFilter(new PorterDuffColorFilter(poaVar.s0, PorterDuff.Mode.SRC_IN));
                    }
                }
            }
            i++;
        }
        kpa kpaVar2 = this.b;
        if (kpaVar2 != null) {
            kpaVar2.setTextColor(poaVar.t0);
        }
        kpa kpaVar3 = this.c;
        if (kpaVar3 != null) {
            kpaVar3.setTextColor(poaVar.t0);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        int textHeight;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        kpa kpaVar = this.b;
        if (kpaVar != null && kpaVar.getVisibility() != 8) {
            z2 = true;
        } else {
            z2 = false;
        }
        kpa[] kpaVarArr = this.a;
        for (kpa kpaVar2 : kpaVarArr) {
            if (kpaVar2 != null && kpaVar2.getVisibility() != 8) {
                if (z2) {
                    textHeight = pm.M(5.0f) + (((i6 / 2) - kpaVar2.getTextHeight()) / 2);
                } else {
                    textHeight = (i6 - kpaVar2.getTextHeight()) / 2;
                }
                int measuredWidth = kpaVar2.getMeasuredWidth();
                int max = Math.max(this.e, Math.min((i5 - measuredWidth) / 2, (i5 - this.f) - measuredWidth));
                int paddingTop = textHeight - kpaVar2.getPaddingTop();
                kpaVar2.layout(max, paddingTop, kpaVar2.getMeasuredWidth() + max, kpaVar2.getMeasuredHeight() + paddingTop);
            }
        }
        if (z2) {
            kpa[] kpaVarArr2 = {this.b, this.c};
            for (int i7 = 0; i7 < 2; i7++) {
                kpa kpaVar3 = kpaVarArr2[i7];
                if (kpaVar3 != null && kpaVar3.getVisibility() != 8) {
                    int i8 = i6 / 2;
                    int textHeight2 = (((i8 - kpaVar3.getTextHeight()) / 2) + i8) - pm.M(2.0f);
                    int measuredWidth2 = kpaVar3.getMeasuredWidth();
                    int max2 = Math.max(this.e, Math.min((i5 - measuredWidth2) / 2, (i5 - this.f) - measuredWidth2));
                    kpaVar3.layout(max2, textHeight2, kpaVar3.getMeasuredWidth() + max2, kpaVar3.getTextHeight() + textHeight2);
                }
            }
        }
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt != kpaVarArr[0] && childAt != kpaVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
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
        kpa[] kpaVarArr = this.a;
        for (kpa kpaVar : kpaVarArr) {
            if (kpaVar != null && kpaVar.getVisibility() != 8) {
                d(kpaVar, max, kpaVar.getPaddingBottom() + kpaVar.getPaddingTop() + pm.M(24.0f));
            }
        }
        kpa kpaVar2 = this.b;
        if (kpaVar2 != null && kpaVar2.getVisibility() != 8) {
            d(this.b, max, pm.M(20.0f));
        }
        kpa kpaVar3 = this.c;
        if (kpaVar3 != null && kpaVar3.getVisibility() != 8) {
            d(this.c, max, pm.M(20.0f));
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != kpaVarArr[0] && childAt != kpaVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
                measureChildWithMargins(childAt, i, 0, i2, 0);
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        kpa kpaVar = this.a[0];
        if (this.h != null && kpaVar != null && kpaVar.getVisibility() == 0) {
            float x = getX() + motionEvent.getX();
            float y = motionEvent.getY();
            poa poaVar = this.w;
            if (x >= poa.p(poaVar) && x <= poa.q(poaVar) && y >= 0.0f && y <= getHeight()) {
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
