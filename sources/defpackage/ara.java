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
public final class ara extends FrameLayout {
    public final ura[] a;
    public ura b;
    public ura c;
    public CharSequence d;
    public int e;
    public Runnable f;
    public byte h;
    public final int[] n;
    public boolean r;
    public final bra s;

    public ara(bra braVar, Context context) {
        super(context);
        this.s = braVar;
        this.a = new ura[2];
        this.n = new int[2];
        setClipChildren(false);
    }

    public final void a(int i) {
        int i2;
        ura uraVar = this.a[i];
        if (uraVar != null) {
            this.n[i] = this.h;
            uraVar.i(null);
            uraVar.setLeftDrawable((Drawable) null);
            uraVar.setDrawablePadding(ol.M(4.0f));
            byte b = this.h;
            bra braVar = this.s;
            if (b == 1) {
                Drawable mutate = getContext().getDrawable(2131231259).mutate();
                mutate.setColorFilter(new PorterDuffColorFilter(braVar.p0, PorterDuff.Mode.SRC_IN));
                uraVar.i(new InsetDrawable(mutate, -ol.M(7.0f), 0, -ol.M(7.0f), 0));
                uraVar.setRightDrawableTopPadding(-ol.M(1.0f));
                uraVar.setDrawablePadding(ol.M(6.0f));
            } else if (b != 2 && b != 3) {
            } else {
                Context context = getContext();
                if (this.h == 2) {
                    i2 = 2131230878;
                } else {
                    i2 = 2131230877;
                }
                Drawable mutate2 = context.getDrawable(i2).mutate();
                mutate2.setColorFilter(new PorterDuffColorFilter(braVar.p0, PorterDuff.Mode.SRC_IN));
                if (this.h == 2) {
                    uraVar.i(mutate2);
                    uraVar.setRightDrawableTopPadding(ol.M(1.0f));
                    return;
                }
                uraVar.setLeftDrawable(mutate2);
                uraVar.setLeftDrawableTopPadding(ol.M(1.0f));
            }
        }
    }

    public final ura b() {
        ura uraVar = new ura(getContext());
        uraVar.setGravity(17);
        uraVar.setTextSize(14);
        uraVar.setTextColor(this.s.q0);
        addView(uraVar, tye.e(-2, -2, 51));
        return uraVar;
    }

    public final void c(int i) {
        ura[] uraVarArr = this.a;
        if (uraVarArr[i] != null) {
            return;
        }
        ura uraVar = new ura(getContext());
        uraVar.setGravity(17);
        uraVar.setTypeface(ol.o());
        uraVar.setTextSize(17);
        bra braVar = this.s;
        uraVar.setTextColor(braVar.p0);
        uraVar.setEmojiColor(braVar.p0);
        uraVar.setDrawablePadding(ol.M(4.0f));
        uraVar.setPadding(0, ol.M(8.0f), 0, ol.M(8.0f));
        uraVar.setRightDrawableTopPadding(-ol.M(1.0f));
        uraVarArr[i] = uraVar;
        if (this.h != 0) {
            a(i);
        }
        addView(uraVar, 0, tye.e(-2, -2, 51));
    }

    public final void d(CharSequence charSequence) {
        this.d = charSequence;
        ura uraVar = this.c;
        int i = 8;
        if (uraVar != null) {
            uraVar.animate().cancel();
            this.c.setVisibility(8);
        }
        ura uraVar2 = this.b;
        if (uraVar2 == null) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            uraVar2 = b();
            this.b = uraVar2;
        }
        uraVar2.animate().cancel();
        this.b.setAlpha(1.0f);
        this.b.setTranslationY(0.0f);
        this.b.k(charSequence);
        ura uraVar3 = this.b;
        if (!TextUtils.isEmpty(charSequence)) {
            i = 0;
        }
        uraVar3.setVisibility(i);
        requestLayout();
    }

    public final void e(CharSequence charSequence, boolean z, long j, j63 j63Var) {
        int M;
        c(0);
        c(1);
        ura[] uraVarArr = this.a;
        ura uraVar = uraVarArr[0];
        ura uraVar2 = uraVarArr[1];
        uraVarArr[0] = uraVar2;
        uraVarArr[1] = uraVar;
        int[] iArr = this.n;
        int i = iArr[0];
        iArr[0] = iArr[1];
        iArr[1] = i;
        uraVar2.animate().cancel();
        uraVar2.k(charSequence);
        uraVar2.setVisibility(0);
        uraVar2.setAlpha(0.0f);
        int M2 = ol.M(16.0f);
        if (!z) {
            M2 = -M2;
        }
        uraVar2.setTranslationY(M2);
        uraVar2.animate().alpha(1.0f).translationY(0.0f).setDuration(j).setInterpolator(j63Var).start();
        uraVar.animate().cancel();
        ViewPropertyAnimator alpha = uraVar.animate().alpha(0.0f);
        if (z) {
            M = -ol.M(16.0f);
        } else {
            M = ol.M(16.0f);
        }
        alpha.translationY(M).setDuration(j).setInterpolator(j63Var).withEndAction(new zqa(uraVar, (byte) 1)).start();
        requestLayout();
    }

    public final void f() {
        bra braVar;
        Drawable rightDrawable;
        int i = 0;
        while (true) {
            ura[] uraVarArr = this.a;
            int length = uraVarArr.length;
            braVar = this.s;
            if (i >= length) {
                break;
            }
            ura uraVar = uraVarArr[i];
            if (uraVar != null) {
                uraVar.setTextColor(braVar.p0);
                uraVar.setEmojiColor(braVar.p0);
                int i2 = this.n[i];
                if (i2 != 0) {
                    if (i2 == 3) {
                        rightDrawable = uraVar.getLeftDrawable();
                    } else {
                        rightDrawable = uraVar.getRightDrawable();
                    }
                    if (rightDrawable != null) {
                        rightDrawable.setColorFilter(new PorterDuffColorFilter(braVar.p0, PorterDuff.Mode.SRC_IN));
                    }
                }
            }
            i++;
        }
        ura uraVar2 = this.b;
        if (uraVar2 != null) {
            uraVar2.setTextColor(braVar.q0);
        }
        ura uraVar3 = this.c;
        if (uraVar3 != null) {
            uraVar3.setTextColor(braVar.q0);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        int textHeight;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        ura uraVar = this.b;
        if (uraVar != null && uraVar.getVisibility() != 8) {
            z2 = true;
        } else {
            z2 = false;
        }
        ura[] uraVarArr = this.a;
        for (ura uraVar2 : uraVarArr) {
            if (uraVar2 != null && uraVar2.getVisibility() != 8) {
                if (z2) {
                    textHeight = ol.M(5.0f) + (((i6 / 2) - uraVar2.getTextHeight()) / 2);
                } else {
                    textHeight = (i6 - uraVar2.getTextHeight()) / 2;
                }
                int measuredWidth = (i5 - uraVar2.getMeasuredWidth()) / 2;
                int paddingTop = textHeight - uraVar2.getPaddingTop();
                uraVar2.layout(measuredWidth, paddingTop, uraVar2.getMeasuredWidth() + measuredWidth, uraVar2.getMeasuredHeight() + paddingTop);
            }
        }
        if (z2) {
            ura[] uraVarArr2 = {this.b, this.c};
            for (int i7 = 0; i7 < 2; i7++) {
                ura uraVar3 = uraVarArr2[i7];
                if (uraVar3 != null && uraVar3.getVisibility() != 8) {
                    int i8 = i6 / 2;
                    int textHeight2 = (((i8 - uraVar3.getTextHeight()) / 2) + i8) - ol.M(2.0f);
                    int measuredWidth2 = (i5 - uraVar3.getMeasuredWidth()) / 2;
                    uraVar3.layout(measuredWidth2, textHeight2, uraVar3.getMeasuredWidth() + measuredWidth2, uraVar3.getTextHeight() + textHeight2);
                }
            }
        }
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt != uraVarArr[0] && childAt != uraVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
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
        ura[] uraVarArr = this.a;
        for (ura uraVar : uraVarArr) {
            if (uraVar != null && uraVar.getVisibility() != 8) {
                uraVar.measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(uraVar.getPaddingBottom() + uraVar.getPaddingTop() + ol.M(24.0f), Integer.MIN_VALUE));
            }
        }
        ura uraVar2 = this.b;
        if (uraVar2 != null && uraVar2.getVisibility() != 8) {
            this.b.measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), Integer.MIN_VALUE));
        }
        ura uraVar3 = this.c;
        if (uraVar3 != null && uraVar3.getVisibility() != 8) {
            this.c.measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), Integer.MIN_VALUE));
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != uraVarArr[0] && childAt != uraVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
                measureChildWithMargins(childAt, i, 0, i2, 0);
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        ura uraVar = this.a[0];
        if (this.f != null && uraVar != null && uraVar.getVisibility() == 0) {
            float x = getX() + motionEvent.getX();
            float y = motionEvent.getY();
            bra braVar = this.s;
            if (x >= bra.n(braVar) && x <= bra.o(braVar) && y >= 0.0f && y <= getHeight()) {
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
