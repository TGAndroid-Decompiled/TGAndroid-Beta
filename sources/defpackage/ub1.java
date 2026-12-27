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
public final class ub1 extends b6b {
    public final byte a0;
    public Object b0;

    public ub1(byte b, Context context, Object obj) {
        super(context, null);
        this.a0 = b;
        this.b0 = obj;
    }

    @Override
    public final boolean H() {
        switch (this.a0) {
            case 3:
            case 9:
                return false;
            default:
                return super.H();
        }
    }

    @Override
    public final boolean I() {
        switch (this.a0) {
            case 9:
                return false;
            default:
                return super.I();
        }
    }

    @Override
    public final void addView(View view) {
        switch (this.a0) {
            case 2:
                if (view instanceof j94) {
                    ViewGroup.LayoutParams layoutParams = ((j94) view).getLayoutParams();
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
        ea5 ea5Var;
        switch (this.a0) {
            case 4:
                super.dispatchDraw(canvas);
                return;
            case 8:
                jua juaVar = (jua) this.b0;
                juaVar.x0();
                super.dispatchDraw(canvas);
                ea5Var = ((e) juaVar).glassEngine;
                ea5Var.g();
                if (!juaVar.R) {
                    an.P(canvas, this, juaVar.getThemedColor(ord.X5), juaVar.g0, 1.0f);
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
        switch (this.a0) {
            case 6:
                if (motionEvent.getY() < ((ri7) this.b0).a0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final Drawable getNewDrawable() {
        switch (this.a0) {
            case 3:
                if (pxa.B0) {
                    int v0 = ord.v0(null, ord.oa, false);
                    ColorDrawable colorDrawable = (ColorDrawable) this.b0;
                    if (colorDrawable == null || colorDrawable.getColor() != v0) {
                        this.b0 = new ColorDrawable(v0);
                    }
                    return (ColorDrawable) this.b0;
                }
                return super.getNewDrawable();
            case 6:
                Drawable m = ((px1) ((ri7) this.b0).g0.J).m();
                if (m == null) {
                    return super.getNewDrawable();
                }
                return m;
            default:
                return super.getNewDrawable();
        }
    }

    @Override
    public final boolean getNewDrawableMotion() {
        switch (this.a0) {
            case 3:
                if (!pxa.B0 && super.getNewDrawableMotion()) {
                    return true;
                }
                return false;
            default:
                return super.getNewDrawableMotion();
        }
    }

    @Override
    public final void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ub1.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4 = 0;
        switch (this.a0) {
            case 0:
                ((gc1) this.b0).k0();
                super.onMeasure(i, i2);
                return;
            case 1:
                ContactsActivity contactsActivity = (ContactsActivity) this.b0;
                measureChildWithMargins(ContactsActivity.i0(contactsActivity), i, 0, i2, 0);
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
                wi6 wi6Var = (wi6) this.b0;
                super.onMeasure(i, i2);
                J();
                int i5 = this.f;
                if (i5 != 0 && i5 < an.M(20.0f)) {
                    wi6Var.J.clearFocus();
                    wi6Var.O.clearFocus();
                }
                FrameLayout frameLayout = wi6Var.L;
                if (this.f > an.M(20.0f)) {
                    i4 = 8;
                }
                frameLayout.setVisibility(i4);
                return;
            case 5:
                xu6 xu6Var = (xu6) this.b0;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) xu6Var.R.getLayoutParams();
                if (xu6Var.H1()) {
                    i3 = an.M(226.0f);
                } else {
                    i3 = 0;
                }
                if (xu6Var.H1() && J() > an.M(20.0f)) {
                    i3 -= J();
                }
                q51 q51Var = q51.x;
                if (q51Var != null && q51Var.m) {
                    super.onMeasure(i, i2);
                    marginLayoutParams.bottomMargin = xr1.h(10.0f, q51.x.e.getMeasuredHeight() + an.M(14.0f), i3);
                } else {
                    marginLayoutParams.bottomMargin = an.M(14.0f) + i3;
                }
                if (!an.S1()) {
                    i4 = an.m;
                }
                ((ViewGroup.MarginLayoutParams) xu6Var.Y.getLayoutParams()).topMargin = an.M(16.0f) + i4;
                ((ViewGroup.MarginLayoutParams) xu6Var.a0.getLayoutParams()).topMargin = an.M(16.0f) + i4;
                ((ViewGroup.MarginLayoutParams) xu6Var.Z.getLayoutParams()).topMargin = an.M(16.0f) + i4;
                TextView textView = xu6Var.l0;
                if (textView != null) {
                    ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).topMargin = an.M(16.0f) + i4;
                }
                if (xu6Var.s0.getMinimumHeight() != i4) {
                    xu6Var.s0.setMinimumHeight(i4);
                }
                if (J() > an.M(20.0f) && xu6Var.c.getVisibility() != 8 && !an.E1() && !xu6Var.e0) {
                    ValueAnimator valueAnimator = xu6Var.d;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    xu6Var.c.setVisibility(8);
                }
                super.onMeasure(i, i2);
                return;
            case 7:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) this.b0;
                View.MeasureSpec.getMode(i);
                View.MeasureSpec.getMode(i2);
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                if (J() <= an.M(20.0f)) {
                    size2 -= popupNotificationActivity.b.getEmojiPadding();
                }
                int i6 = size2;
                int childCount = getChildCount();
                for (int i7 = 0; i7 < childCount; i7++) {
                    View childAt = getChildAt(i7);
                    if (childAt.getVisibility() != 8) {
                        if (popupNotificationActivity.b.a1(childAt)) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                        } else if (childAt == popupNotificationActivity.b.F2) {
                            measureChildWithMargins(childAt, i, 0, i2, 0);
                        } else {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(an.M(10.0f), an.M(2.0f) + i6), 1073741824));
                        }
                    }
                }
                return;
            case 9:
                super.onMeasure(i, i2);
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((gnd) this.b0).c.getMeasuredHeight() + an.M(24.0f));
                return;
            case 10:
                int size3 = View.MeasureSpec.getSize(i);
                int size4 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size3, size4);
                ybe ybeVar = (ybe) this.b0;
                if (ybeVar.e0.getVisibility() != 8 && J() < an.M(20.0f)) {
                    size4 -= an.M(230.0f) + ybe.k0(ybeVar).d;
                }
                ybeVar.w.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(size4, 1073741824));
                ybeVar.e0.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(230.0f), 1073741824));
                for (int i8 = 0; i8 < getChildCount(); i8++) {
                    View childAt2 = getChildAt(i8);
                    if (childAt2 != ybeVar.w && childAt2 != ybeVar.e0 && childAt2.getVisibility() != 8) {
                        measureChildWithMargins(childAt2, i, 0, i2, 0);
                    }
                }
                return;
        }
    }

    @Override
    public final void updateColors() {
        switch (this.a0) {
            case 8:
                try {
                    ((jua) this.b0).y0();
                    return;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            default:
                return;
        }
    }

    public ub1(Context context, yw5 yw5Var) {
        super(context, yw5Var);
        this.a0 = (byte) 3;
    }
}
