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
public final class jqa extends FrameLayout {
    public final dra[] a;
    public dra b;
    public dra c;
    public CharSequence d;
    public int e;
    public Runnable f;
    public byte h;
    public final int[] n;
    public boolean r;
    public final kqa s;

    public jqa(kqa kqaVar, Context context) {
        super(context);
        this.s = kqaVar;
        this.a = new dra[2];
        this.n = new int[2];
        setClipChildren(false);
    }

    public final void a(int i) {
        int i2;
        dra draVar = this.a[i];
        if (draVar != null) {
            this.n[i] = this.h;
            draVar.i(null);
            draVar.setLeftDrawable((Drawable) null);
            draVar.setDrawablePadding(gl.M(4.0f));
            byte b = this.h;
            kqa kqaVar = this.s;
            if (b == 1) {
                Drawable mutate = getContext().getDrawable(2131231259).mutate();
                mutate.setColorFilter(new PorterDuffColorFilter(kqaVar.p0, PorterDuff.Mode.SRC_IN));
                draVar.i(new InsetDrawable(mutate, -gl.M(7.0f), 0, -gl.M(7.0f), 0));
                draVar.setRightDrawableTopPadding(-gl.M(1.0f));
                draVar.setDrawablePadding(gl.M(6.0f));
            } else if (b != 2 && b != 3) {
            } else {
                Context context = getContext();
                if (this.h == 2) {
                    i2 = 2131230878;
                } else {
                    i2 = 2131230877;
                }
                Drawable mutate2 = context.getDrawable(i2).mutate();
                mutate2.setColorFilter(new PorterDuffColorFilter(kqaVar.p0, PorterDuff.Mode.SRC_IN));
                if (this.h == 2) {
                    draVar.i(mutate2);
                    draVar.setRightDrawableTopPadding(gl.M(1.0f));
                    return;
                }
                draVar.setLeftDrawable(mutate2);
                draVar.setLeftDrawableTopPadding(gl.M(1.0f));
            }
        }
    }

    public final dra b() {
        dra draVar = new dra(getContext());
        draVar.setGravity(17);
        draVar.setTextSize(14);
        draVar.setTextColor(this.s.q0);
        addView(draVar, uxe.e(-2, -2, 51));
        return draVar;
    }

    public final void c(int i) {
        dra[] draVarArr = this.a;
        if (draVarArr[i] != null) {
            return;
        }
        dra draVar = new dra(getContext());
        draVar.setGravity(17);
        draVar.setTypeface(gl.o());
        draVar.setTextSize(17);
        kqa kqaVar = this.s;
        draVar.setTextColor(kqaVar.p0);
        draVar.setEmojiColor(kqaVar.p0);
        draVar.setDrawablePadding(gl.M(4.0f));
        draVar.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        draVar.setRightDrawableTopPadding(-gl.M(1.0f));
        draVarArr[i] = draVar;
        if (this.h != 0) {
            a(i);
        }
        addView(draVar, 0, uxe.e(-2, -2, 51));
    }

    public final void d(CharSequence charSequence) {
        this.d = charSequence;
        dra draVar = this.c;
        int i = 8;
        if (draVar != null) {
            draVar.animate().cancel();
            this.c.setVisibility(8);
        }
        dra draVar2 = this.b;
        if (draVar2 == null) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            draVar2 = b();
            this.b = draVar2;
        }
        draVar2.animate().cancel();
        this.b.setAlpha(1.0f);
        this.b.setTranslationY(0.0f);
        this.b.k(charSequence);
        dra draVar3 = this.b;
        if (!TextUtils.isEmpty(charSequence)) {
            i = 0;
        }
        draVar3.setVisibility(i);
        requestLayout();
    }

    public final void e(CharSequence charSequence, boolean z, long j, q53 q53Var) {
        int M;
        c(0);
        c(1);
        dra[] draVarArr = this.a;
        dra draVar = draVarArr[0];
        dra draVar2 = draVarArr[1];
        draVarArr[0] = draVar2;
        draVarArr[1] = draVar;
        int[] iArr = this.n;
        int i = iArr[0];
        iArr[0] = iArr[1];
        iArr[1] = i;
        draVar2.animate().cancel();
        draVar2.k(charSequence);
        draVar2.setVisibility(0);
        draVar2.setAlpha(0.0f);
        int M2 = gl.M(16.0f);
        if (!z) {
            M2 = -M2;
        }
        draVar2.setTranslationY(M2);
        draVar2.animate().alpha(1.0f).translationY(0.0f).setDuration(j).setInterpolator(q53Var).start();
        draVar.animate().cancel();
        ViewPropertyAnimator alpha = draVar.animate().alpha(0.0f);
        if (z) {
            M = -gl.M(16.0f);
        } else {
            M = gl.M(16.0f);
        }
        alpha.translationY(M).setDuration(j).setInterpolator(q53Var).withEndAction(new iqa(draVar, (byte) 1)).start();
        requestLayout();
    }

    public final void f() {
        kqa kqaVar;
        Drawable rightDrawable;
        int i = 0;
        while (true) {
            dra[] draVarArr = this.a;
            int length = draVarArr.length;
            kqaVar = this.s;
            if (i >= length) {
                break;
            }
            dra draVar = draVarArr[i];
            if (draVar != null) {
                draVar.setTextColor(kqaVar.p0);
                draVar.setEmojiColor(kqaVar.p0);
                int i2 = this.n[i];
                if (i2 != 0) {
                    if (i2 == 3) {
                        rightDrawable = draVar.getLeftDrawable();
                    } else {
                        rightDrawable = draVar.getRightDrawable();
                    }
                    if (rightDrawable != null) {
                        rightDrawable.setColorFilter(new PorterDuffColorFilter(kqaVar.p0, PorterDuff.Mode.SRC_IN));
                    }
                }
            }
            i++;
        }
        dra draVar2 = this.b;
        if (draVar2 != null) {
            draVar2.setTextColor(kqaVar.q0);
        }
        dra draVar3 = this.c;
        if (draVar3 != null) {
            draVar3.setTextColor(kqaVar.q0);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        int textHeight;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        dra draVar = this.b;
        if (draVar != null && draVar.getVisibility() != 8) {
            z2 = true;
        } else {
            z2 = false;
        }
        dra[] draVarArr = this.a;
        for (dra draVar2 : draVarArr) {
            if (draVar2 != null && draVar2.getVisibility() != 8) {
                if (z2) {
                    textHeight = gl.M(5.0f) + (((i6 / 2) - draVar2.getTextHeight()) / 2);
                } else {
                    textHeight = (i6 - draVar2.getTextHeight()) / 2;
                }
                int measuredWidth = (i5 - draVar2.getMeasuredWidth()) / 2;
                int paddingTop = textHeight - draVar2.getPaddingTop();
                draVar2.layout(measuredWidth, paddingTop, draVar2.getMeasuredWidth() + measuredWidth, draVar2.getMeasuredHeight() + paddingTop);
            }
        }
        if (z2) {
            dra[] draVarArr2 = {this.b, this.c};
            for (int i7 = 0; i7 < 2; i7++) {
                dra draVar3 = draVarArr2[i7];
                if (draVar3 != null && draVar3.getVisibility() != 8) {
                    int i8 = i6 / 2;
                    int textHeight2 = (((i8 - draVar3.getTextHeight()) / 2) + i8) - gl.M(2.0f);
                    int measuredWidth2 = (i5 - draVar3.getMeasuredWidth()) / 2;
                    draVar3.layout(measuredWidth2, textHeight2, draVar3.getMeasuredWidth() + measuredWidth2, draVar3.getTextHeight() + textHeight2);
                }
            }
        }
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt != draVarArr[0] && childAt != draVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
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
        dra[] draVarArr = this.a;
        for (dra draVar : draVarArr) {
            if (draVar != null && draVar.getVisibility() != 8) {
                draVar.measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(draVar.getPaddingBottom() + draVar.getPaddingTop() + gl.M(24.0f), Integer.MIN_VALUE));
            }
        }
        dra draVar2 = this.b;
        if (draVar2 != null && draVar2.getVisibility() != 8) {
            this.b.measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), Integer.MIN_VALUE));
        }
        dra draVar3 = this.c;
        if (draVar3 != null && draVar3.getVisibility() != 8) {
            this.c.measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), Integer.MIN_VALUE));
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != draVarArr[0] && childAt != draVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
                measureChildWithMargins(childAt, i, 0, i2, 0);
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        dra draVar = this.a[0];
        if (this.f != null && draVar != null && draVar.getVisibility() == 0) {
            float x = getX() + motionEvent.getX();
            float y = motionEvent.getY();
            kqa kqaVar = this.s;
            if (x >= kqa.n(kqaVar) && x <= kqa.o(kqaVar) && y >= 0.0f && y <= getHeight()) {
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
