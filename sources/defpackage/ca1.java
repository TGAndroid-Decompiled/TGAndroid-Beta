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
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.PopupNotificationActivity;
public final class ca1 extends cqa {
    public final byte a0;
    public Object b0;

    public ca1(byte b, Context context, Object obj) {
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
                if (view instanceof w34) {
                    ViewGroup.LayoutParams layoutParams = ((w34) view).getLayoutParams();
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
        switch (this.a0) {
            case 4:
                super.dispatchDraw(canvas);
                return;
            case 8:
                jfa jfaVar = (jfa) this.b0;
                jfaVar.w0();
                super.dispatchDraw(canvas);
                jfa.e0(jfaVar).g();
                if (!jfaVar.R) {
                    pm.P(canvas, this, jfaVar.getThemedColor(ave.X5), jfaVar.g0, 1.0f);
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
                if (motionEvent.getY() < ((s87) this.b0).a0) {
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
                if (oia.B0) {
                    int v0 = ave.v0(null, ave.oa, false);
                    ColorDrawable colorDrawable = (ColorDrawable) this.b0;
                    if (colorDrawable == null || colorDrawable.getColor() != v0) {
                        this.b0 = new ColorDrawable(v0);
                    }
                    return (ColorDrawable) this.b0;
                }
                return super.getNewDrawable();
            case 6:
                Drawable m = ((uu1) ((s87) this.b0).g0.J).m();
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
                if (!oia.B0 && super.getNewDrawableMotion()) {
                    return true;
                }
                return false;
            default:
                return super.getNewDrawableMotion();
        }
    }

    @Override
    public final void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ca1.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4 = 0;
        switch (this.a0) {
            case 0:
                ((la1) this.b0).j0();
                super.onMeasure(i, i2);
                return;
            case 1:
                ContactsActivity contactsActivity = (ContactsActivity) this.b0;
                measureChildWithMargins(ContactsActivity.f0(contactsActivity), i, 0, i2, 0);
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
                i96 i96Var = (i96) this.b0;
                super.onMeasure(i, i2);
                J();
                int i5 = this.f;
                if (i5 != 0 && i5 < pm.M(20.0f)) {
                    i96Var.J.clearFocus();
                    i96Var.O.clearFocus();
                }
                FrameLayout frameLayout = i96Var.L;
                if (this.f > pm.M(20.0f)) {
                    i4 = 8;
                }
                frameLayout.setVisibility(i4);
                return;
            case 5:
                tl6 tl6Var = (tl6) this.b0;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) tl6Var.R.getLayoutParams();
                if (tl6Var.H1()) {
                    i3 = pm.M(226.0f);
                } else {
                    i3 = 0;
                }
                if (tl6Var.H1() && J() > pm.M(20.0f)) {
                    i3 -= J();
                }
                c41 c41Var = c41.x;
                if (c41Var != null && c41Var.m) {
                    super.onMeasure(i, i2);
                    marginLayoutParams.bottomMargin = vp1.h(10.0f, c41.x.e.getMeasuredHeight() + pm.M(14.0f), i3);
                } else {
                    marginLayoutParams.bottomMargin = pm.M(14.0f) + i3;
                }
                if (!pm.S1()) {
                    i4 = pm.m;
                }
                ((ViewGroup.MarginLayoutParams) tl6Var.Y.getLayoutParams()).topMargin = pm.M(16.0f) + i4;
                ((ViewGroup.MarginLayoutParams) tl6Var.a0.getLayoutParams()).topMargin = pm.M(16.0f) + i4;
                ((ViewGroup.MarginLayoutParams) tl6Var.Z.getLayoutParams()).topMargin = pm.M(16.0f) + i4;
                TextView textView = tl6Var.l0;
                if (textView != null) {
                    ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).topMargin = pm.M(16.0f) + i4;
                }
                if (tl6Var.s0.getMinimumHeight() != i4) {
                    tl6Var.s0.setMinimumHeight(i4);
                }
                if (J() > pm.M(20.0f) && tl6Var.c.getVisibility() != 8 && !pm.E1() && !tl6Var.e0) {
                    ValueAnimator valueAnimator = tl6Var.d;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    tl6Var.c.setVisibility(8);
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
                if (J() <= pm.M(20.0f)) {
                    size2 -= popupNotificationActivity.b.getEmojiPadding();
                }
                int i6 = size2;
                int childCount = getChildCount();
                for (int i7 = 0; i7 < childCount; i7++) {
                    View childAt = getChildAt(i7);
                    if (childAt.getVisibility() != 8) {
                        if (popupNotificationActivity.b.b1(childAt)) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                        } else if (childAt == popupNotificationActivity.b.F2) {
                            measureChildWithMargins(childAt, i, 0, i2, 0);
                        } else {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(pm.M(10.0f), pm.M(2.0f) + i6), 1073741824));
                        }
                    }
                }
                return;
            case 9:
                super.onMeasure(i, i2);
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((sqe) this.b0).c.getMeasuredHeight() + pm.M(24.0f));
                return;
            case 10:
                int size3 = View.MeasureSpec.getSize(i);
                int size4 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size3, size4);
                nef nefVar = (nef) this.b0;
                if (nefVar.e0.getVisibility() != 8 && J() < pm.M(20.0f)) {
                    size4 -= pm.M(230.0f) + nef.j0(nefVar).d;
                }
                nefVar.w.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(size4, 1073741824));
                nefVar.e0.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(230.0f), 1073741824));
                for (int i8 = 0; i8 < getChildCount(); i8++) {
                    View childAt2 = getChildAt(i8);
                    if (childAt2 != nefVar.w && childAt2 != nefVar.e0 && childAt2.getVisibility() != 8) {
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
                    ((jfa) this.b0).x0();
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            default:
                return;
        }
    }

    public ca1(Context context, fo5 fo5Var) {
        super(context, fo5Var);
        this.a0 = (byte) 3;
    }
}
