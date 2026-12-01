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
public final class kqa extends FrameLayout {
    public final era[] a;
    public era b;
    public era c;
    public CharSequence d;
    public int e;
    public Runnable f;
    public byte h;
    public final int[] n;
    public boolean r;
    public final lqa s;

    public kqa(lqa lqaVar, Context context) {
        super(context);
        this.s = lqaVar;
        this.a = new era[2];
        this.n = new int[2];
        setClipChildren(false);
    }

    public final void a(int i) {
        int i2;
        era eraVar = this.a[i];
        if (eraVar != null) {
            this.n[i] = this.h;
            eraVar.i(null);
            eraVar.setLeftDrawable((Drawable) null);
            eraVar.setDrawablePadding(gl.M(4.0f));
            byte b = this.h;
            lqa lqaVar = this.s;
            if (b == 1) {
                Drawable mutate = getContext().getDrawable(2131231259).mutate();
                mutate.setColorFilter(new PorterDuffColorFilter(lqaVar.p0, PorterDuff.Mode.SRC_IN));
                eraVar.i(new InsetDrawable(mutate, -gl.M(7.0f), 0, -gl.M(7.0f), 0));
                eraVar.setRightDrawableTopPadding(-gl.M(1.0f));
                eraVar.setDrawablePadding(gl.M(6.0f));
            } else if (b != 2 && b != 3) {
            } else {
                Context context = getContext();
                if (this.h == 2) {
                    i2 = 2131230878;
                } else {
                    i2 = 2131230877;
                }
                Drawable mutate2 = context.getDrawable(i2).mutate();
                mutate2.setColorFilter(new PorterDuffColorFilter(lqaVar.p0, PorterDuff.Mode.SRC_IN));
                if (this.h == 2) {
                    eraVar.i(mutate2);
                    eraVar.setRightDrawableTopPadding(gl.M(1.0f));
                    return;
                }
                eraVar.setLeftDrawable(mutate2);
                eraVar.setLeftDrawableTopPadding(gl.M(1.0f));
            }
        }
    }

    public final era b() {
        era eraVar = new era(getContext());
        eraVar.setGravity(17);
        eraVar.setTextSize(14);
        eraVar.setTextColor(this.s.q0);
        addView(eraVar, vxe.e(-2, -2, 51));
        return eraVar;
    }

    public final void c(int i) {
        era[] eraVarArr = this.a;
        if (eraVarArr[i] != null) {
            return;
        }
        era eraVar = new era(getContext());
        eraVar.setGravity(17);
        eraVar.setTypeface(gl.o());
        eraVar.setTextSize(17);
        lqa lqaVar = this.s;
        eraVar.setTextColor(lqaVar.p0);
        eraVar.setEmojiColor(lqaVar.p0);
        eraVar.setDrawablePadding(gl.M(4.0f));
        eraVar.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        eraVar.setRightDrawableTopPadding(-gl.M(1.0f));
        eraVarArr[i] = eraVar;
        if (this.h != 0) {
            a(i);
        }
        addView(eraVar, 0, vxe.e(-2, -2, 51));
    }

    public final void d(CharSequence charSequence) {
        this.d = charSequence;
        era eraVar = this.c;
        int i = 8;
        if (eraVar != null) {
            eraVar.animate().cancel();
            this.c.setVisibility(8);
        }
        era eraVar2 = this.b;
        if (eraVar2 == null) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            eraVar2 = b();
            this.b = eraVar2;
        }
        eraVar2.animate().cancel();
        this.b.setAlpha(1.0f);
        this.b.setTranslationY(0.0f);
        this.b.k(charSequence);
        era eraVar3 = this.b;
        if (!TextUtils.isEmpty(charSequence)) {
            i = 0;
        }
        eraVar3.setVisibility(i);
        requestLayout();
    }

    public final void e(CharSequence charSequence, boolean z, long j, q53 q53Var) {
        int M;
        c(0);
        c(1);
        era[] eraVarArr = this.a;
        era eraVar = eraVarArr[0];
        era eraVar2 = eraVarArr[1];
        eraVarArr[0] = eraVar2;
        eraVarArr[1] = eraVar;
        int[] iArr = this.n;
        int i = iArr[0];
        iArr[0] = iArr[1];
        iArr[1] = i;
        eraVar2.animate().cancel();
        eraVar2.k(charSequence);
        eraVar2.setVisibility(0);
        eraVar2.setAlpha(0.0f);
        int M2 = gl.M(16.0f);
        if (!z) {
            M2 = -M2;
        }
        eraVar2.setTranslationY(M2);
        eraVar2.animate().alpha(1.0f).translationY(0.0f).setDuration(j).setInterpolator(q53Var).start();
        eraVar.animate().cancel();
        ViewPropertyAnimator alpha = eraVar.animate().alpha(0.0f);
        if (z) {
            M = -gl.M(16.0f);
        } else {
            M = gl.M(16.0f);
        }
        alpha.translationY(M).setDuration(j).setInterpolator(q53Var).withEndAction(new jqa(eraVar, (byte) 1)).start();
        requestLayout();
    }

    public final void f() {
        lqa lqaVar;
        Drawable rightDrawable;
        int i = 0;
        while (true) {
            era[] eraVarArr = this.a;
            int length = eraVarArr.length;
            lqaVar = this.s;
            if (i >= length) {
                break;
            }
            era eraVar = eraVarArr[i];
            if (eraVar != null) {
                eraVar.setTextColor(lqaVar.p0);
                eraVar.setEmojiColor(lqaVar.p0);
                int i2 = this.n[i];
                if (i2 != 0) {
                    if (i2 == 3) {
                        rightDrawable = eraVar.getLeftDrawable();
                    } else {
                        rightDrawable = eraVar.getRightDrawable();
                    }
                    if (rightDrawable != null) {
                        rightDrawable.setColorFilter(new PorterDuffColorFilter(lqaVar.p0, PorterDuff.Mode.SRC_IN));
                    }
                }
            }
            i++;
        }
        era eraVar2 = this.b;
        if (eraVar2 != null) {
            eraVar2.setTextColor(lqaVar.q0);
        }
        era eraVar3 = this.c;
        if (eraVar3 != null) {
            eraVar3.setTextColor(lqaVar.q0);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        int textHeight;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        era eraVar = this.b;
        if (eraVar != null && eraVar.getVisibility() != 8) {
            z2 = true;
        } else {
            z2 = false;
        }
        era[] eraVarArr = this.a;
        for (era eraVar2 : eraVarArr) {
            if (eraVar2 != null && eraVar2.getVisibility() != 8) {
                if (z2) {
                    textHeight = gl.M(5.0f) + (((i6 / 2) - eraVar2.getTextHeight()) / 2);
                } else {
                    textHeight = (i6 - eraVar2.getTextHeight()) / 2;
                }
                int measuredWidth = (i5 - eraVar2.getMeasuredWidth()) / 2;
                int paddingTop = textHeight - eraVar2.getPaddingTop();
                eraVar2.layout(measuredWidth, paddingTop, eraVar2.getMeasuredWidth() + measuredWidth, eraVar2.getMeasuredHeight() + paddingTop);
            }
        }
        if (z2) {
            era[] eraVarArr2 = {this.b, this.c};
            for (int i7 = 0; i7 < 2; i7++) {
                era eraVar3 = eraVarArr2[i7];
                if (eraVar3 != null && eraVar3.getVisibility() != 8) {
                    int i8 = i6 / 2;
                    int textHeight2 = (((i8 - eraVar3.getTextHeight()) / 2) + i8) - gl.M(2.0f);
                    int measuredWidth2 = (i5 - eraVar3.getMeasuredWidth()) / 2;
                    eraVar3.layout(measuredWidth2, textHeight2, eraVar3.getMeasuredWidth() + measuredWidth2, eraVar3.getTextHeight() + textHeight2);
                }
            }
        }
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt != eraVarArr[0] && childAt != eraVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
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
        int max = Math.max(0, size - (this.e << 1));
        era[] eraVarArr = this.a;
        for (era eraVar : eraVarArr) {
            if (eraVar != null && eraVar.getVisibility() != 8) {
                eraVar.measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(eraVar.getPaddingBottom() + eraVar.getPaddingTop() + gl.M(24.0f), Integer.MIN_VALUE));
            }
        }
        era eraVar2 = this.b;
        if (eraVar2 != null && eraVar2.getVisibility() != 8) {
            this.b.measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), Integer.MIN_VALUE));
        }
        era eraVar3 = this.c;
        if (eraVar3 != null && eraVar3.getVisibility() != 8) {
            this.c.measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), Integer.MIN_VALUE));
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != eraVarArr[0] && childAt != eraVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
                measureChildWithMargins(childAt, i, 0, i2, 0);
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        era eraVar = this.a[0];
        if (this.f != null && eraVar != null && eraVar.getVisibility() == 0) {
            float x = getX() + motionEvent.getX();
            float y = motionEvent.getY();
            lqa lqaVar = this.s;
            if (x >= lqa.n(lqaVar) && x <= lqa.o(lqaVar) && y >= 0.0f && y <= getHeight()) {
                z = true;
            } else {
                z = false;
            }
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 3) {
                        return this.r;
                    }
                    this.r = false;
                    return true;
                }
                if (this.r && z) {
                    playSoundEffect(0);
                    this.f.run();
                }
                this.r = false;
                return true;
            }
            this.r = z;
            return z;
        }
        this.r = false;
        return false;
    }
}
