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
public final class bb1 extends l4b {
    public final byte a0;
    public Object b0;

    public bb1(byte b, Context context, Object obj) {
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
                if (view instanceof i84) {
                    ViewGroup.LayoutParams layoutParams = ((i84) view).getLayoutParams();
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
        b95 b95Var;
        switch (this.a0) {
            case 4:
                super.dispatchDraw(canvas);
                return;
            case 8:
                ata ataVar = (ata) this.b0;
                ataVar.w0();
                super.dispatchDraw(canvas);
                b95Var = ((e) ataVar).glassEngine;
                b95Var.g();
                if (!ataVar.R) {
                    cm.P(canvas, this, ataVar.getThemedColor(j6c.X5), ataVar.h0, 1.0f);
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
                if (motionEvent.getY() < ((ph7) this.b0).a0) {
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
                if (hwa.C0) {
                    int v0 = j6c.v0(null, j6c.oa, false);
                    ColorDrawable colorDrawable = (ColorDrawable) this.b0;
                    if (colorDrawable == null || colorDrawable.getColor() != v0) {
                        this.b0 = new ColorDrawable(v0);
                    }
                    return (ColorDrawable) this.b0;
                }
                return super.getNewDrawable();
            case 6:
                Drawable m = ((xw1) ((ph7) this.b0).g0.J).m();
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
                if (!hwa.C0 && super.getNewDrawableMotion()) {
                    return true;
                }
                return false;
            default:
                return super.getNewDrawableMotion();
        }
    }

    @Override
    public final void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bb1.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5 = 0;
        switch (this.a0) {
            case 0:
                ((nb1) this.b0).j0();
                super.onMeasure(i, i2);
                return;
            case 1:
                ContactsActivity contactsActivity = (ContactsActivity) this.b0;
                measureChildWithMargins(ContactsActivity.h0(contactsActivity), i, 0, i2, 0);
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
                th6 th6Var = (th6) this.b0;
                super.onMeasure(i, i2);
                J();
                int i6 = this.f;
                if (i6 != 0 && i6 < cm.M(20.0f)) {
                    th6Var.J.clearFocus();
                    th6Var.O.clearFocus();
                }
                FrameLayout frameLayout = th6Var.L;
                if (this.f > cm.M(20.0f)) {
                    i5 = 8;
                }
                frameLayout.setVisibility(i5);
                return;
            case 5:
                ut6 ut6Var = (ut6) this.b0;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ut6Var.R.getLayoutParams();
                if (ut6Var.A1()) {
                    i3 = cm.M(226.0f);
                } else {
                    i3 = 0;
                }
                if (ut6Var.A1() && J() > cm.M(20.0f)) {
                    i3 -= J();
                }
                w41 w41Var = w41.x;
                if (w41Var != null && w41Var.m) {
                    super.onMeasure(i, i2);
                    marginLayoutParams.bottomMargin = fr1.h(10.0f, w41.x.e.getMeasuredHeight() + cm.M(14.0f), i3);
                } else {
                    marginLayoutParams.bottomMargin = cm.M(14.0f) + i3;
                }
                if (!cm.R1()) {
                    i5 = cm.m;
                }
                ((ViewGroup.MarginLayoutParams) ut6Var.Y.getLayoutParams()).topMargin = cm.M(16.0f) + i5;
                ((ViewGroup.MarginLayoutParams) ut6Var.a0.getLayoutParams()).topMargin = cm.M(16.0f) + i5;
                ((ViewGroup.MarginLayoutParams) ut6Var.Z.getLayoutParams()).topMargin = cm.M(16.0f) + i5;
                TextView textView = ut6Var.l0;
                if (textView != null) {
                    ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).topMargin = cm.M(16.0f) + i5;
                }
                if (ut6Var.s0.getMinimumHeight() != i5) {
                    ut6Var.s0.setMinimumHeight(i5);
                }
                if (J() > cm.M(20.0f) && ut6Var.c.getVisibility() != 8 && !cm.D1() && !ut6Var.e0) {
                    ValueAnimator valueAnimator = ut6Var.d;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ut6Var.c.setVisibility(8);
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
                if (J() <= cm.M(20.0f)) {
                    size2 -= popupNotificationActivity.b.getEmojiPadding();
                }
                int i7 = size2;
                int childCount = getChildCount();
                for (int i8 = 0; i8 < childCount; i8++) {
                    View childAt = getChildAt(i8);
                    if (childAt.getVisibility() != 8) {
                        if (popupNotificationActivity.b.X0(childAt)) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                        } else if (childAt == popupNotificationActivity.b.F2) {
                            measureChildWithMargins(childAt, i, 0, i2, 0);
                        } else {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(cm.M(10.0f), cm.M(2.0f) + i7), 1073741824));
                        }
                    }
                }
                return;
            case 9:
                super.onMeasure(i, i2);
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((a2c) this.b0).c.getMeasuredHeight() + cm.M(24.0f));
                return;
            case 10:
                int size3 = View.MeasureSpec.getSize(i);
                int size4 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size3, size4);
                mqc mqcVar = (mqc) this.b0;
                if (mqcVar.e0.getVisibility() != 8 && J() < cm.M(20.0f)) {
                    i4 = size4 - (cm.M(230.0f) + mqc.j0(mqcVar).d);
                } else {
                    i4 = size4;
                }
                mqcVar.w.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
                mqcVar.e0.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(230.0f), 1073741824));
                while (i5 < getChildCount()) {
                    View childAt2 = getChildAt(i5);
                    if (childAt2 != mqcVar.w && childAt2 != mqcVar.e0 && childAt2.getVisibility() != 8) {
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(size4, 1073741824));
                    }
                    i5++;
                }
                return;
        }
    }

    @Override
    public final void updateColors() {
        switch (this.a0) {
            case 8:
                try {
                    ((ata) this.b0).x0();
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            default:
                return;
        }
    }

    public bb1(Context context, aw5 aw5Var) {
        super(context, aw5Var);
        this.a0 = (byte) 3;
    }
}
