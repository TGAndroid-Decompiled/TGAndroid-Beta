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
public final class ca1 extends kua {
    public final byte T;
    public Object U;

    public ca1(byte b, Context context, Object obj) {
        super(context, null);
        this.T = b;
        this.U = obj;
    }

    @Override
    public final boolean H() {
        switch (this.T) {
            case 3:
            case 9:
                return false;
            default:
                return super.H();
        }
    }

    @Override
    public final boolean I() {
        switch (this.T) {
            case 9:
                return false;
            default:
                return super.I();
        }
    }

    @Override
    public final void addView(View view) {
        switch (this.T) {
            case 2:
                if (view instanceof w44) {
                    ViewGroup.LayoutParams layoutParams = ((w44) view).getLayoutParams();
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
        switch (this.T) {
            case 4:
                super.dispatchDraw(canvas);
                return;
            case 8:
                yia yiaVar = (yia) this.U;
                yiaVar.p0();
                super.dispatchDraw(canvas);
                yia.Z(yiaVar).g();
                if (!yiaVar.O) {
                    ul.P(canvas, this, yiaVar.getThemedColor(svb.d6), yiaVar.d0, 1.0f);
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
        switch (this.T) {
            case 6:
                if (motionEvent.getY() < ((ga7) this.U).U) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final Drawable getNewDrawable() {
        switch (this.T) {
            case 3:
                if (fma.C0) {
                    int x0 = svb.x0(null, svb.ua, false);
                    ColorDrawable colorDrawable = (ColorDrawable) this.U;
                    if (colorDrawable == null || colorDrawable.getColor() != x0) {
                        this.U = new ColorDrawable(x0);
                    }
                    return (ColorDrawable) this.U;
                }
                return super.getNewDrawable();
            case 6:
                Drawable m = ((ew1) ((ga7) this.U).d0.G).m();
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
        switch (this.T) {
            case 3:
                if (!fma.C0 && super.getNewDrawableMotion()) {
                    return true;
                }
                return false;
            default:
                return super.getNewDrawableMotion();
        }
    }

    @Override
    public final void onLayout(boolean r18, int r19, int r20, int r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ca1.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4 = 8;
        int i5 = 0;
        switch (this.T) {
            case 0:
                ((oa1) this.U).c0();
                super.onMeasure(i, i2);
                return;
            case 1:
                ContactsActivity contactsActivity = (ContactsActivity) this.U;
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
                ja6 ja6Var = (ja6) this.U;
                super.onMeasure(i, i2);
                J();
                int i6 = this.f;
                if (i6 != 0 && i6 < ul.M(20.0f)) {
                    ja6Var.G.clearFocus();
                    ja6Var.L.clearFocus();
                }
                FrameLayout frameLayout = ja6Var.I;
                if (this.f <= ul.M(20.0f)) {
                    i4 = 0;
                }
                frameLayout.setVisibility(i4);
                return;
            case 5:
                im6 im6Var = (im6) this.U;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) im6Var.O.getLayoutParams();
                if (im6Var.s1()) {
                    i3 = ul.M(226.0f);
                } else {
                    i3 = 0;
                }
                if (im6Var.s1() && J() > ul.M(20.0f)) {
                    i3 -= J();
                }
                z31 z31Var = z31.x;
                if (z31Var != null && z31Var.m) {
                    super.onMeasure(i, i2);
                    marginLayoutParams.bottomMargin = f10.A(10.0f, z31.x.e.getMeasuredHeight() + ul.M(14.0f), i3);
                } else {
                    marginLayoutParams.bottomMargin = ul.M(14.0f) + i3;
                }
                if (!ul.Q1()) {
                    i5 = ul.m;
                }
                ((ViewGroup.MarginLayoutParams) im6Var.V.getLayoutParams()).topMargin = ul.M(16.0f) + i5;
                ((ViewGroup.MarginLayoutParams) im6Var.X.getLayoutParams()).topMargin = ul.M(16.0f) + i5;
                ((ViewGroup.MarginLayoutParams) im6Var.W.getLayoutParams()).topMargin = ul.M(16.0f) + i5;
                TextView textView = im6Var.g0;
                if (textView != null) {
                    ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).topMargin = ul.M(16.0f) + i5;
                }
                if (im6Var.n0.getMinimumHeight() != i5) {
                    im6Var.n0.setMinimumHeight(i5);
                }
                if (J() > ul.M(20.0f) && im6Var.c.getVisibility() != 8 && !ul.C1() && !im6Var.b0) {
                    ValueAnimator valueAnimator = im6Var.d;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    im6Var.c.setVisibility(8);
                }
                super.onMeasure(i, i2);
                return;
            case 7:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) this.U;
                View.MeasureSpec.getMode(i);
                View.MeasureSpec.getMode(i2);
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                if (J() <= ul.M(20.0f)) {
                    size2 -= popupNotificationActivity.b.getEmojiPadding();
                }
                int i7 = size2;
                int childCount = getChildCount();
                for (int i8 = 0; i8 < childCount; i8++) {
                    View childAt = getChildAt(i8);
                    if (childAt.getVisibility() != 8) {
                        if (popupNotificationActivity.b.U0(childAt)) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                        } else if (childAt == popupNotificationActivity.b.C2) {
                            measureChildWithMargins(childAt, i, 0, i2, 0);
                        } else {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(ul.M(10.0f), ul.M(2.0f) + i7), 1073741824));
                        }
                    }
                }
                return;
            case 9:
                super.onMeasure(i, i2);
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((jrb) this.U).c.getMeasuredHeight() + ul.M(24.0f));
                return;
        }
    }

    @Override
    public final void updateColors() {
        switch (this.T) {
            case 8:
                try {
                    ((yia) this.U).q0();
                    return;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            default:
                return;
        }
    }

    public ca1(Context context, fp5 fp5Var) {
        super(context, fp5Var);
        this.T = (byte) 3;
    }
}
