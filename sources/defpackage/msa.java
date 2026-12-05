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
public final class msa extends FrameLayout {
    public final gta[] a;
    public gta b;
    public gta c;
    public CharSequence d;
    public int e;
    public Runnable f;
    public byte h;
    public final int[] n;
    public boolean r;
    public final nsa s;

    public msa(nsa nsaVar, Context context) {
        super(context);
        this.s = nsaVar;
        this.a = new gta[2];
        this.n = new int[2];
        setClipChildren(false);
    }

    public final void a(int i) {
        int i2;
        gta gtaVar = this.a[i];
        if (gtaVar != null) {
            this.n[i] = this.h;
            gtaVar.i(null);
            gtaVar.setLeftDrawable((Drawable) null);
            gtaVar.setDrawablePadding(pl.M(4.0f));
            byte b = this.h;
            nsa nsaVar = this.s;
            if (b == 1) {
                Drawable mutate = getContext().getDrawable(2131231259).mutate();
                mutate.setColorFilter(new PorterDuffColorFilter(nsaVar.p0, PorterDuff.Mode.SRC_IN));
                gtaVar.i(new InsetDrawable(mutate, -pl.M(7.0f), 0, -pl.M(7.0f), 0));
                gtaVar.setRightDrawableTopPadding(-pl.M(1.0f));
                gtaVar.setDrawablePadding(pl.M(6.0f));
            } else if (b != 2 && b != 3) {
            } else {
                Context context = getContext();
                if (this.h == 2) {
                    i2 = 2131230878;
                } else {
                    i2 = 2131230877;
                }
                Drawable mutate2 = context.getDrawable(i2).mutate();
                mutate2.setColorFilter(new PorterDuffColorFilter(nsaVar.p0, PorterDuff.Mode.SRC_IN));
                if (this.h == 2) {
                    gtaVar.i(mutate2);
                    gtaVar.setRightDrawableTopPadding(pl.M(1.0f));
                    return;
                }
                gtaVar.setLeftDrawable(mutate2);
                gtaVar.setLeftDrawableTopPadding(pl.M(1.0f));
            }
        }
    }

    public final gta b() {
        gta gtaVar = new gta(getContext());
        gtaVar.setGravity(17);
        gtaVar.setTextSize(14);
        gtaVar.setTextColor(this.s.q0);
        addView(gtaVar, j0f.e(-2, -2, 51));
        return gtaVar;
    }

    public final void c(int i) {
        gta[] gtaVarArr = this.a;
        if (gtaVarArr[i] != null) {
            return;
        }
        gta gtaVar = new gta(getContext());
        gtaVar.setGravity(17);
        gtaVar.setTypeface(pl.o());
        gtaVar.setTextSize(17);
        nsa nsaVar = this.s;
        gtaVar.setTextColor(nsaVar.p0);
        gtaVar.setEmojiColor(nsaVar.p0);
        gtaVar.setDrawablePadding(pl.M(4.0f));
        gtaVar.setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
        gtaVar.setRightDrawableTopPadding(-pl.M(1.0f));
        gtaVarArr[i] = gtaVar;
        if (this.h != 0) {
            a(i);
        }
        addView(gtaVar, 0, j0f.e(-2, -2, 51));
    }

    public final void d(CharSequence charSequence) {
        this.d = charSequence;
        gta gtaVar = this.c;
        int i = 8;
        if (gtaVar != null) {
            gtaVar.animate().cancel();
            this.c.setVisibility(8);
        }
        gta gtaVar2 = this.b;
        if (gtaVar2 == null) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            gtaVar2 = b();
            this.b = gtaVar2;
        }
        gtaVar2.animate().cancel();
        this.b.setAlpha(1.0f);
        this.b.setTranslationY(0.0f);
        this.b.k(charSequence);
        gta gtaVar3 = this.b;
        if (!TextUtils.isEmpty(charSequence)) {
            i = 0;
        }
        gtaVar3.setVisibility(i);
        requestLayout();
    }

    public final void e(CharSequence charSequence, boolean z, long j, j63 j63Var) {
        int M;
        c(0);
        c(1);
        gta[] gtaVarArr = this.a;
        gta gtaVar = gtaVarArr[0];
        gta gtaVar2 = gtaVarArr[1];
        gtaVarArr[0] = gtaVar2;
        gtaVarArr[1] = gtaVar;
        int[] iArr = this.n;
        int i = iArr[0];
        iArr[0] = iArr[1];
        iArr[1] = i;
        gtaVar2.animate().cancel();
        gtaVar2.k(charSequence);
        gtaVar2.setVisibility(0);
        gtaVar2.setAlpha(0.0f);
        int M2 = pl.M(16.0f);
        if (!z) {
            M2 = -M2;
        }
        gtaVar2.setTranslationY(M2);
        gtaVar2.animate().alpha(1.0f).translationY(0.0f).setDuration(j).setInterpolator(j63Var).start();
        gtaVar.animate().cancel();
        ViewPropertyAnimator alpha = gtaVar.animate().alpha(0.0f);
        if (z) {
            M = -pl.M(16.0f);
        } else {
            M = pl.M(16.0f);
        }
        alpha.translationY(M).setDuration(j).setInterpolator(j63Var).withEndAction(new lsa(gtaVar, (byte) 1)).start();
        requestLayout();
    }

    public final void f() {
        nsa nsaVar;
        Drawable rightDrawable;
        int i = 0;
        while (true) {
            gta[] gtaVarArr = this.a;
            int length = gtaVarArr.length;
            nsaVar = this.s;
            if (i >= length) {
                break;
            }
            gta gtaVar = gtaVarArr[i];
            if (gtaVar != null) {
                gtaVar.setTextColor(nsaVar.p0);
                gtaVar.setEmojiColor(nsaVar.p0);
                int i2 = this.n[i];
                if (i2 != 0) {
                    if (i2 == 3) {
                        rightDrawable = gtaVar.getLeftDrawable();
                    } else {
                        rightDrawable = gtaVar.getRightDrawable();
                    }
                    if (rightDrawable != null) {
                        rightDrawable.setColorFilter(new PorterDuffColorFilter(nsaVar.p0, PorterDuff.Mode.SRC_IN));
                    }
                }
            }
            i++;
        }
        gta gtaVar2 = this.b;
        if (gtaVar2 != null) {
            gtaVar2.setTextColor(nsaVar.q0);
        }
        gta gtaVar3 = this.c;
        if (gtaVar3 != null) {
            gtaVar3.setTextColor(nsaVar.q0);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        int textHeight;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        gta gtaVar = this.b;
        if (gtaVar != null && gtaVar.getVisibility() != 8) {
            z2 = true;
        } else {
            z2 = false;
        }
        gta[] gtaVarArr = this.a;
        for (gta gtaVar2 : gtaVarArr) {
            if (gtaVar2 != null && gtaVar2.getVisibility() != 8) {
                if (z2) {
                    textHeight = pl.M(5.0f) + (((i6 / 2) - gtaVar2.getTextHeight()) / 2);
                } else {
                    textHeight = (i6 - gtaVar2.getTextHeight()) / 2;
                }
                int measuredWidth = (i5 - gtaVar2.getMeasuredWidth()) / 2;
                int paddingTop = textHeight - gtaVar2.getPaddingTop();
                gtaVar2.layout(measuredWidth, paddingTop, gtaVar2.getMeasuredWidth() + measuredWidth, gtaVar2.getMeasuredHeight() + paddingTop);
            }
        }
        if (z2) {
            gta[] gtaVarArr2 = {this.b, this.c};
            for (int i7 = 0; i7 < 2; i7++) {
                gta gtaVar3 = gtaVarArr2[i7];
                if (gtaVar3 != null && gtaVar3.getVisibility() != 8) {
                    int i8 = i6 / 2;
                    int textHeight2 = (((i8 - gtaVar3.getTextHeight()) / 2) + i8) - pl.M(2.0f);
                    int measuredWidth2 = (i5 - gtaVar3.getMeasuredWidth()) / 2;
                    gtaVar3.layout(measuredWidth2, textHeight2, gtaVar3.getMeasuredWidth() + measuredWidth2, gtaVar3.getTextHeight() + textHeight2);
                }
            }
        }
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt != gtaVarArr[0] && childAt != gtaVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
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
        gta[] gtaVarArr = this.a;
        for (gta gtaVar : gtaVarArr) {
            if (gtaVar != null && gtaVar.getVisibility() != 8) {
                gtaVar.measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gtaVar.getPaddingBottom() + gtaVar.getPaddingTop() + pl.M(24.0f), Integer.MIN_VALUE));
            }
        }
        gta gtaVar2 = this.b;
        if (gtaVar2 != null && gtaVar2.getVisibility() != 8) {
            this.b.measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), Integer.MIN_VALUE));
        }
        gta gtaVar3 = this.c;
        if (gtaVar3 != null && gtaVar3.getVisibility() != 8) {
            this.c.measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), Integer.MIN_VALUE));
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != gtaVarArr[0] && childAt != gtaVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
                measureChildWithMargins(childAt, i, 0, i2, 0);
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        gta gtaVar = this.a[0];
        if (this.f != null && gtaVar != null && gtaVar.getVisibility() == 0) {
            float x = getX() + motionEvent.getX();
            float y = motionEvent.getY();
            nsa nsaVar = this.s;
            if (x >= nsa.n(nsaVar) && x <= nsa.o(nsaVar) && y >= 0.0f && y <= getHeight()) {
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
