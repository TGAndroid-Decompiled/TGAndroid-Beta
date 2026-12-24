package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.PopupNotificationActivity;
public final class ha1 extends oya {
    public final byte U;
    public Object V;

    public ha1(byte b, Context context, Object obj) {
        super(context, null);
        this.U = b;
        this.V = obj;
    }

    @Override
    public final boolean H() {
        switch (this.U) {
            case 3:
            case 9:
                return false;
            default:
                return super.H();
        }
    }

    @Override
    public final boolean I() {
        switch (this.U) {
            case 9:
                return false;
            default:
                return super.I();
        }
    }

    @Override
    public final void addView(View view) {
        switch (this.U) {
            case 2:
                if (view instanceof n54) {
                    ViewGroup.LayoutParams layoutParams = ((n54) view).getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = new FrameLayout.LayoutParams(-1, -2);
                    }
                    if (layoutParams instanceof FrameLayout.LayoutParams) {
                        ((FrameLayout.LayoutParams) layoutParams).gravity = 87;
                    }
                    view.setLayoutParams(layoutParams);
                }
                super.addView(view);
                return;
            default:
                super.addView(view);
                return;
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        x45 x45Var;
        switch (this.U) {
            case 4:
                super.dispatchDraw(canvas);
                return;
            case 8:
                bna bnaVar = (bna) this.V;
                bnaVar.q0();
                super.dispatchDraw(canvas);
                x45Var = ((e) bnaVar).glassEngine;
                x45Var.g();
                if (!bnaVar.O) {
                    bm.P(canvas, this, bnaVar.getThemedColor(p0c.X5), bnaVar.e0, 1.0f);
                    return;
                }
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.U) {
            case 6:
                if (motionEvent.getY() < ((bd7) this.V).U) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final Drawable getNewDrawable() {
        switch (this.U) {
            case 3:
                if (hqa.B0) {
                    int v0 = p0c.v0(null, p0c.oa, false);
                    ColorDrawable colorDrawable = (ColorDrawable) this.V;
                    if (colorDrawable == null || colorDrawable.getColor() != v0) {
                        this.V = new ColorDrawable(v0);
                    }
                    return (ColorDrawable) this.V;
                }
                return super.getNewDrawable();
            case 6:
                Drawable l = ((xv1) ((bd7) this.V).d0.G).l();
                if (l == null) {
                    return super.getNewDrawable();
                }
                return l;
            default:
                return super.getNewDrawable();
        }
    }

    @Override
    public final boolean getNewDrawableMotion() {
        switch (this.U) {
            case 3:
                if (!hqa.B0 && super.getNewDrawableMotion()) {
                    return true;
                }
                return false;
            default:
                return super.getNewDrawableMotion();
        }
    }

    @Override
    public final void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ha1.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5 = 0;
        switch (this.U) {
            case 0:
                ((ta1) this.V).c0();
                super.onMeasure(i, i2);
                return;
            case 1:
                ContactsActivity contactsActivity = (ContactsActivity) this.V;
                measureChildWithMargins(ContactsActivity.a0(contactsActivity), i, 0, i2, 0);
                ((ViewGroup.MarginLayoutParams) contactsActivity.c.getLayoutParams()).topMargin = contactsActivity.d.getPaddingTop() + ((ViewGroup.MarginLayoutParams) contactsActivity.d.getLayoutParams()).topMargin;
                super.onMeasure(i, i2);
                return;
            case 2:
            case 3:
            case 6:
            case 8:
            default:
                super.onMeasure(i, i2);
                return;
            case 4:
                bd6 bd6Var = (bd6) this.V;
                super.onMeasure(i, i2);
                J();
                int i6 = this.f;
                if (i6 != 0 && i6 < bm.M(20.0f)) {
                    bd6Var.G.clearFocus();
                    bd6Var.L.clearFocus();
                }
                FrameLayout frameLayout = bd6Var.I;
                if (this.f > bm.M(20.0f)) {
                    i5 = 8;
                }
                frameLayout.setVisibility(i5);
                return;
            case 5:
                cp6 cp6Var = (cp6) this.V;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) cp6Var.O.getLayoutParams();
                if (cp6Var.A1()) {
                    i3 = bm.M(226.0f);
                } else {
                    i3 = 0;
                }
                if (cp6Var.A1() && J() > bm.M(20.0f)) {
                    i3 -= J();
                }
                b41 b41Var = b41.x;
                if (b41Var != null && b41Var.m) {
                    super.onMeasure(i, i2);
                    marginLayoutParams.bottomMargin = xr1.k(10.0f, b41.x.e.getMeasuredHeight() + bm.M(14.0f), i3);
                } else {
                    marginLayoutParams.bottomMargin = bm.M(14.0f) + i3;
                }
                if (!bm.S1()) {
                    i5 = bm.m;
                }
                ((ViewGroup.MarginLayoutParams) cp6Var.V.getLayoutParams()).topMargin = bm.M(16.0f) + i5;
                ((ViewGroup.MarginLayoutParams) cp6Var.X.getLayoutParams()).topMargin = bm.M(16.0f) + i5;
                ((ViewGroup.MarginLayoutParams) cp6Var.W.getLayoutParams()).topMargin = bm.M(16.0f) + i5;
                TextView textView = cp6Var.i0;
                if (textView != null) {
                    ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).topMargin = bm.M(16.0f) + i5;
                }
                if (cp6Var.p0.getMinimumHeight() != i5) {
                    cp6Var.p0.setMinimumHeight(i5);
                }
                if (J() > bm.M(20.0f) && cp6Var.c.getVisibility() != 8 && !bm.E1() && !cp6Var.b0) {
                    ValueAnimator valueAnimator = cp6Var.d;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    cp6Var.c.setVisibility(8);
                }
                super.onMeasure(i, i2);
                return;
            case 7:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) this.V;
                View.MeasureSpec.getMode(i);
                View.MeasureSpec.getMode(i2);
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                if (J() <= bm.M(20.0f)) {
                    size2 -= popupNotificationActivity.b.getEmojiPadding();
                }
                int i7 = size2;
                int childCount = getChildCount();
                for (int i8 = 0; i8 < childCount; i8++) {
                    View childAt = getChildAt(i8);
                    if (childAt.getVisibility() != 8) {
                        if (popupNotificationActivity.b.V0(childAt)) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                        } else if (childAt == popupNotificationActivity.b.C2) {
                            measureChildWithMargins(childAt, i, 0, i2, 0);
                        } else {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(bm.M(10.0f), bm.M(2.0f) + i7), 1073741824));
                        }
                    }
                }
                return;
            case 9:
                super.onMeasure(i, i2);
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((gwb) this.V).c.getMeasuredHeight() + bm.M(24.0f));
                return;
            case 10:
                int size3 = View.MeasureSpec.getSize(i);
                int size4 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size3, size4);
                lkc lkcVar = (lkc) this.V;
                if (lkcVar.b0.getVisibility() != 8 && J() < bm.M(20.0f)) {
                    i4 = size4 - (bm.M(230.0f) + lkc.c0(lkcVar).d);
                } else {
                    i4 = size4;
                }
                lkcVar.w.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
                lkcVar.b0.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(230.0f), 1073741824));
                while (i5 < getChildCount()) {
                    View childAt2 = getChildAt(i5);
                    if (childAt2 != lkcVar.w && childAt2 != lkcVar.b0 && childAt2.getVisibility() != 8) {
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(size4, 1073741824));
                    }
                    i5++;
                }
                return;
        }
    }

    @Override
    public final void updateColors() {
        switch (this.U) {
            case 8:
                try {
                    ((bna) this.V).r0();
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            default:
                return;
        }
    }

    public ha1(Context context, tr5 tr5Var) {
        super(context, tr5Var);
        this.U = (byte) 3;
    }
}
