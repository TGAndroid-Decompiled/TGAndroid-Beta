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
public final class ha1 extends bva {
    public final byte T;
    public Object U;

    public ha1(byte b, Context context, Object obj) {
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
                if (view instanceof y44) {
                    ViewGroup.LayoutParams layoutParams = ((y44) view).getLayoutParams();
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
                mja mjaVar = (mja) this.U;
                mjaVar.q0();
                super.dispatchDraw(canvas);
                mja.a0(mjaVar).g();
                if (!mjaVar.O) {
                    am.P(canvas, this, mjaVar.getThemedColor(jwb.d6), mjaVar.e0, 1.0f);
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
                if (motionEvent.getY() < ((ya7) this.U).U) {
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
                if (uma.C0) {
                    int x0 = jwb.x0(null, jwb.ua, false);
                    ColorDrawable colorDrawable = (ColorDrawable) this.U;
                    if (colorDrawable == null || colorDrawable.getColor() != x0) {
                        this.U = new ColorDrawable(x0);
                    }
                    return (ColorDrawable) this.U;
                }
                return super.getNewDrawable();
            case 6:
                Drawable m = ((fw1) ((ya7) this.U).d0.G).m();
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
                if (!uma.C0 && super.getNewDrawableMotion()) {
                    return true;
                }
                return false;
            default:
                return super.getNewDrawableMotion();
        }
    }

    @Override
    public final void onLayout(boolean r18, int r19, int r20, int r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ha1.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5 = 0;
        switch (this.T) {
            case 0:
                ((ta1) this.U).d0();
                super.onMeasure(i, i2);
                return;
            case 1:
                ContactsActivity contactsActivity = (ContactsActivity) this.U;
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
                ob6 ob6Var = (ob6) this.U;
                super.onMeasure(i, i2);
                J();
                int i6 = this.f;
                if (i6 != 0 && i6 < am.M(20.0f)) {
                    ob6Var.G.clearFocus();
                    ob6Var.L.clearFocus();
                }
                FrameLayout frameLayout = ob6Var.I;
                if (this.f > am.M(20.0f)) {
                    i5 = 8;
                }
                frameLayout.setVisibility(i5);
                return;
            case 5:
                nn6 nn6Var = (nn6) this.U;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) nn6Var.O.getLayoutParams();
                if (nn6Var.t1()) {
                    i3 = am.M(226.0f);
                } else {
                    i3 = 0;
                }
                if (nn6Var.t1() && J() > am.M(20.0f)) {
                    i3 -= J();
                }
                e41 e41Var = e41.x;
                if (e41Var != null && e41Var.m) {
                    super.onMeasure(i, i2);
                    marginLayoutParams.bottomMargin = j10.A(10.0f, e41.x.e.getMeasuredHeight() + am.M(14.0f), i3);
                } else {
                    marginLayoutParams.bottomMargin = am.M(14.0f) + i3;
                }
                if (!am.R1()) {
                    i5 = am.m;
                }
                ((ViewGroup.MarginLayoutParams) nn6Var.V.getLayoutParams()).topMargin = am.M(16.0f) + i5;
                ((ViewGroup.MarginLayoutParams) nn6Var.X.getLayoutParams()).topMargin = am.M(16.0f) + i5;
                ((ViewGroup.MarginLayoutParams) nn6Var.W.getLayoutParams()).topMargin = am.M(16.0f) + i5;
                TextView textView = nn6Var.i0;
                if (textView != null) {
                    ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).topMargin = am.M(16.0f) + i5;
                }
                if (nn6Var.p0.getMinimumHeight() != i5) {
                    nn6Var.p0.setMinimumHeight(i5);
                }
                if (J() > am.M(20.0f) && nn6Var.c.getVisibility() != 8 && !am.D1() && !nn6Var.b0) {
                    ValueAnimator valueAnimator = nn6Var.d;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    nn6Var.c.setVisibility(8);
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
                if (J() <= am.M(20.0f)) {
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
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(am.M(10.0f), am.M(2.0f) + i7), 1073741824));
                        }
                    }
                }
                return;
            case 9:
                super.onMeasure(i, i2);
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((asb) this.U).c.getMeasuredHeight() + am.M(24.0f));
                return;
            case 10:
                int size3 = View.MeasureSpec.getSize(i);
                int size4 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size3, size4);
                tfc tfcVar = (tfc) this.U;
                if (tfcVar.b0.getVisibility() != 8 && J() < am.M(20.0f)) {
                    i4 = size4 - (am.M(230.0f) + tfc.d0(tfcVar).d);
                } else {
                    i4 = size4;
                }
                tfcVar.w.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
                tfcVar.b0.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(230.0f), 1073741824));
                while (i5 < getChildCount()) {
                    View childAt2 = getChildAt(i5);
                    if (childAt2 != tfcVar.w && childAt2 != tfcVar.b0 && childAt2.getVisibility() != 8) {
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(size4, 1073741824));
                    }
                    i5++;
                }
                return;
        }
    }

    @Override
    public final void updateColors() {
        switch (this.T) {
            case 8:
                try {
                    ((mja) this.U).r0();
                    return;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            default:
                return;
        }
    }

    public ha1(Context context, iq5 iq5Var) {
        super(context, iq5Var);
        this.T = (byte) 3;
    }
}
