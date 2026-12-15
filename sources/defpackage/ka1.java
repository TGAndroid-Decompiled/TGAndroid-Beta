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
public final class ka1 extends jwa {
    public final byte U;
    public Object V;

    public ka1(byte b, Context context, Object obj) {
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
                if (view instanceof m54) {
                    ViewGroup.LayoutParams layoutParams = ((m54) view).getLayoutParams();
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
        switch (this.U) {
            case 4:
                super.dispatchDraw(canvas);
                return;
            case 8:
                wka wkaVar = (wka) this.V;
                wkaVar.q0();
                super.dispatchDraw(canvas);
                wka.a0(wkaVar).g();
                if (!wkaVar.O) {
                    bm.P(canvas, this, wkaVar.getThemedColor(vxb.X5), wkaVar.e0, 1.0f);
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
                if (motionEvent.getY() < ((sb7) this.V).U) {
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
                if (doa.C0) {
                    int v0 = vxb.v0(null, vxb.oa, false);
                    ColorDrawable colorDrawable = (ColorDrawable) this.V;
                    if (colorDrawable == null || colorDrawable.getColor() != v0) {
                        this.V = new ColorDrawable(v0);
                    }
                    return (ColorDrawable) this.V;
                }
                return super.getNewDrawable();
            case 6:
                Drawable m = ((ew1) ((sb7) this.V).d0.G).m();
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
        switch (this.U) {
            case 3:
                if (!doa.C0 && super.getNewDrawableMotion()) {
                    return true;
                }
                return false;
            default:
                return super.getNewDrawableMotion();
        }
    }

    @Override
    public final void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ka1.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5 = 0;
        switch (this.U) {
            case 0:
                ((wa1) this.V).d0();
                super.onMeasure(i, i2);
                return;
            case 1:
                ContactsActivity contactsActivity = (ContactsActivity) this.V;
                measureChildWithMargins(ContactsActivity.b0(contactsActivity), i, 0, i2, 0);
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
                kc6 kc6Var = (kc6) this.V;
                super.onMeasure(i, i2);
                J();
                int i6 = this.f;
                if (i6 != 0 && i6 < bm.M(20.0f)) {
                    kc6Var.G.clearFocus();
                    kc6Var.L.clearFocus();
                }
                FrameLayout frameLayout = kc6Var.I;
                if (this.f > bm.M(20.0f)) {
                    i5 = 8;
                }
                frameLayout.setVisibility(i5);
                return;
            case 5:
                io6 io6Var = (io6) this.V;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) io6Var.O.getLayoutParams();
                if (io6Var.t1()) {
                    i3 = bm.M(226.0f);
                } else {
                    i3 = 0;
                }
                if (io6Var.t1() && J() > bm.M(20.0f)) {
                    i3 -= J();
                }
                e41 e41Var = e41.x;
                if (e41Var != null && e41Var.m) {
                    super.onMeasure(i, i2);
                    marginLayoutParams.bottomMargin = ds1.k(10.0f, e41.x.e.getMeasuredHeight() + bm.M(14.0f), i3);
                } else {
                    marginLayoutParams.bottomMargin = bm.M(14.0f) + i3;
                }
                if (!bm.R1()) {
                    i5 = bm.m;
                }
                ((ViewGroup.MarginLayoutParams) io6Var.V.getLayoutParams()).topMargin = bm.M(16.0f) + i5;
                ((ViewGroup.MarginLayoutParams) io6Var.X.getLayoutParams()).topMargin = bm.M(16.0f) + i5;
                ((ViewGroup.MarginLayoutParams) io6Var.W.getLayoutParams()).topMargin = bm.M(16.0f) + i5;
                TextView textView = io6Var.i0;
                if (textView != null) {
                    ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).topMargin = bm.M(16.0f) + i5;
                }
                if (io6Var.p0.getMinimumHeight() != i5) {
                    io6Var.p0.setMinimumHeight(i5);
                }
                if (J() > bm.M(20.0f) && io6Var.c.getVisibility() != 8 && !bm.D1() && !io6Var.b0) {
                    ValueAnimator valueAnimator = io6Var.d;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    io6Var.c.setVisibility(8);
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
                        if (popupNotificationActivity.b.U0(childAt)) {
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
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((mtb) this.V).c.getMeasuredHeight() + bm.M(24.0f));
                return;
            case 10:
                int size3 = View.MeasureSpec.getSize(i);
                int size4 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size3, size4);
                mhc mhcVar = (mhc) this.V;
                if (mhcVar.b0.getVisibility() != 8 && J() < bm.M(20.0f)) {
                    i4 = size4 - (bm.M(230.0f) + mhc.d0(mhcVar).d);
                } else {
                    i4 = size4;
                }
                mhcVar.w.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
                mhcVar.b0.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(230.0f), 1073741824));
                while (i5 < getChildCount()) {
                    View childAt2 = getChildAt(i5);
                    if (childAt2 != mhcVar.w && childAt2 != mhcVar.b0 && childAt2.getVisibility() != 8) {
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
                    ((wka) this.V).r0();
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            default:
                return;
        }
    }

    public ka1(Context context, dr5 dr5Var) {
        super(context, dr5Var);
        this.U = (byte) 3;
    }
}
