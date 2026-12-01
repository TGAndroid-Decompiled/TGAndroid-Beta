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
public final class gqa extends FrameLayout {
    public final ara[] a;
    public ara b;
    public ara c;
    public CharSequence d;
    public int e;
    public Runnable f;
    public byte h;
    public final int[] n;
    public boolean r;
    public final hqa s;

    public gqa(hqa hqaVar, Context context) {
        super(context);
        this.s = hqaVar;
        this.a = new ara[2];
        this.n = new int[2];
        setClipChildren(false);
    }

    public final void a(int i) {
        int i2;
        ara araVar = this.a[i];
        if (araVar != null) {
            this.n[i] = this.h;
            araVar.i(null);
            araVar.setLeftDrawable((Drawable) null);
            araVar.setDrawablePadding(gl.M(4.0f));
            byte b = this.h;
            hqa hqaVar = this.s;
            if (b == 1) {
                Drawable mutate = getContext().getDrawable(2131231259).mutate();
                mutate.setColorFilter(new PorterDuffColorFilter(hqaVar.p0, PorterDuff.Mode.SRC_IN));
                araVar.i(new InsetDrawable(mutate, -gl.M(7.0f), 0, -gl.M(7.0f), 0));
                araVar.setRightDrawableTopPadding(-gl.M(1.0f));
                araVar.setDrawablePadding(gl.M(6.0f));
            } else if (b != 2 && b != 3) {
            } else {
                Context context = getContext();
                if (this.h == 2) {
                    i2 = 2131230878;
                } else {
                    i2 = 2131230877;
                }
                Drawable mutate2 = context.getDrawable(i2).mutate();
                mutate2.setColorFilter(new PorterDuffColorFilter(hqaVar.p0, PorterDuff.Mode.SRC_IN));
                if (this.h == 2) {
                    araVar.i(mutate2);
                    araVar.setRightDrawableTopPadding(gl.M(1.0f));
                    return;
                }
                araVar.setLeftDrawable(mutate2);
                araVar.setLeftDrawableTopPadding(gl.M(1.0f));
            }
        }
    }

    public final ara b() {
        ara araVar = new ara(getContext());
        araVar.setGravity(17);
        araVar.setTextSize(14);
        araVar.setTextColor(this.s.q0);
        addView(araVar, rxe.e(-2, -2, 51));
        return araVar;
    }

    public final void c(int i) {
        ara[] araVarArr = this.a;
        if (araVarArr[i] != null) {
            return;
        }
        ara araVar = new ara(getContext());
        araVar.setGravity(17);
        araVar.setTypeface(gl.o());
        araVar.setTextSize(17);
        hqa hqaVar = this.s;
        araVar.setTextColor(hqaVar.p0);
        araVar.setEmojiColor(hqaVar.p0);
        araVar.setDrawablePadding(gl.M(4.0f));
        araVar.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        araVar.setRightDrawableTopPadding(-gl.M(1.0f));
        araVarArr[i] = araVar;
        if (this.h != 0) {
            a(i);
        }
        addView(araVar, 0, rxe.e(-2, -2, 51));
    }

    public final void d(CharSequence charSequence) {
        this.d = charSequence;
        ara araVar = this.c;
        int i = 8;
        if (araVar != null) {
            araVar.animate().cancel();
            this.c.setVisibility(8);
        }
        ara araVar2 = this.b;
        if (araVar2 == null) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            araVar2 = b();
            this.b = araVar2;
        }
        araVar2.animate().cancel();
        this.b.setAlpha(1.0f);
        this.b.setTranslationY(0.0f);
        this.b.k(charSequence);
        ara araVar3 = this.b;
        if (!TextUtils.isEmpty(charSequence)) {
            i = 0;
        }
        araVar3.setVisibility(i);
        requestLayout();
    }

    public final void e(CharSequence charSequence, boolean z, long j, q53 q53Var) {
        int M;
        c(0);
        c(1);
        ara[] araVarArr = this.a;
        ara araVar = araVarArr[0];
        ara araVar2 = araVarArr[1];
        araVarArr[0] = araVar2;
        araVarArr[1] = araVar;
        int[] iArr = this.n;
        int i = iArr[0];
        iArr[0] = iArr[1];
        iArr[1] = i;
        araVar2.animate().cancel();
        araVar2.k(charSequence);
        araVar2.setVisibility(0);
        araVar2.setAlpha(0.0f);
        int M2 = gl.M(16.0f);
        if (!z) {
            M2 = -M2;
        }
        araVar2.setTranslationY(M2);
        araVar2.animate().alpha(1.0f).translationY(0.0f).setDuration(j).setInterpolator(q53Var).start();
        araVar.animate().cancel();
        ViewPropertyAnimator alpha = araVar.animate().alpha(0.0f);
        if (z) {
            M = -gl.M(16.0f);
        } else {
            M = gl.M(16.0f);
        }
        alpha.translationY(M).setDuration(j).setInterpolator(q53Var).withEndAction(new fqa(araVar, (byte) 1)).start();
        requestLayout();
    }

    public final void f() {
        hqa hqaVar;
        Drawable rightDrawable;
        int i = 0;
        while (true) {
            ara[] araVarArr = this.a;
            int length = araVarArr.length;
            hqaVar = this.s;
            if (i >= length) {
                break;
            }
            ara araVar = araVarArr[i];
            if (araVar != null) {
                araVar.setTextColor(hqaVar.p0);
                araVar.setEmojiColor(hqaVar.p0);
                int i2 = this.n[i];
                if (i2 != 0) {
                    if (i2 == 3) {
                        rightDrawable = araVar.getLeftDrawable();
                    } else {
                        rightDrawable = araVar.getRightDrawable();
                    }
                    if (rightDrawable != null) {
                        rightDrawable.setColorFilter(new PorterDuffColorFilter(hqaVar.p0, PorterDuff.Mode.SRC_IN));
                    }
                }
            }
            i++;
        }
        ara araVar2 = this.b;
        if (araVar2 != null) {
            araVar2.setTextColor(hqaVar.q0);
        }
        ara araVar3 = this.c;
        if (araVar3 != null) {
            araVar3.setTextColor(hqaVar.q0);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        int textHeight;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        ara araVar = this.b;
        if (araVar != null && araVar.getVisibility() != 8) {
            z2 = true;
        } else {
            z2 = false;
        }
        ara[] araVarArr = this.a;
        for (ara araVar2 : araVarArr) {
            if (araVar2 != null && araVar2.getVisibility() != 8) {
                if (z2) {
                    textHeight = gl.M(5.0f) + (((i6 / 2) - araVar2.getTextHeight()) / 2);
                } else {
                    textHeight = (i6 - araVar2.getTextHeight()) / 2;
                }
                int measuredWidth = (i5 - araVar2.getMeasuredWidth()) / 2;
                int paddingTop = textHeight - araVar2.getPaddingTop();
                araVar2.layout(measuredWidth, paddingTop, araVar2.getMeasuredWidth() + measuredWidth, araVar2.getMeasuredHeight() + paddingTop);
            }
        }
        if (z2) {
            ara[] araVarArr2 = {this.b, this.c};
            for (int i7 = 0; i7 < 2; i7++) {
                ara araVar3 = araVarArr2[i7];
                if (araVar3 != null && araVar3.getVisibility() != 8) {
                    int i8 = i6 / 2;
                    int textHeight2 = (((i8 - araVar3.getTextHeight()) / 2) + i8) - gl.M(2.0f);
                    int measuredWidth2 = (i5 - araVar3.getMeasuredWidth()) / 2;
                    araVar3.layout(measuredWidth2, textHeight2, araVar3.getMeasuredWidth() + measuredWidth2, araVar3.getTextHeight() + textHeight2);
                }
            }
        }
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt != araVarArr[0] && childAt != araVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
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
        ara[] araVarArr = this.a;
        for (ara araVar : araVarArr) {
            if (araVar != null && araVar.getVisibility() != 8) {
                araVar.measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(araVar.getPaddingBottom() + araVar.getPaddingTop() + gl.M(24.0f), Integer.MIN_VALUE));
            }
        }
        ara araVar2 = this.b;
        if (araVar2 != null && araVar2.getVisibility() != 8) {
            this.b.measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), Integer.MIN_VALUE));
        }
        ara araVar3 = this.c;
        if (araVar3 != null && araVar3.getVisibility() != 8) {
            this.c.measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), Integer.MIN_VALUE));
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != araVarArr[0] && childAt != araVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
                measureChildWithMargins(childAt, i, 0, i2, 0);
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        ara araVar = this.a[0];
        if (this.f != null && araVar != null && araVar.getVisibility() == 0) {
            float x = getX() + motionEvent.getX();
            float y = motionEvent.getY();
            hqa hqaVar = this.s;
            if (x >= hqa.n(hqaVar) && x <= hqa.o(hqaVar) && y >= 0.0f && y <= getHeight()) {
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
