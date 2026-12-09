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
public final class ha1 extends hva {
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
                if (view instanceof a54) {
                    ViewGroup.LayoutParams layoutParams = ((a54) view).getLayoutParams();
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
                tja tjaVar = (tja) this.U;
                tjaVar.p0();
                super.dispatchDraw(canvas);
                tja.Z(tjaVar).g();
                if (!tjaVar.O) {
                    bm.P(canvas, this, tjaVar.getThemedColor(nwb.d6), tjaVar.e0, 1.0f);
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
                if (motionEvent.getY() < ((lb7) this.U).U) {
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
                if (bna.C0) {
                    int x0 = nwb.x0(null, nwb.ua, false);
                    ColorDrawable colorDrawable = (ColorDrawable) this.U;
                    if (colorDrawable == null || colorDrawable.getColor() != x0) {
                        this.U = new ColorDrawable(x0);
                    }
                    return (ColorDrawable) this.U;
                }
                return super.getNewDrawable();
            case 6:
                Drawable m = ((iw1) ((lb7) this.U).d0.G).m();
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
                if (!bna.C0 && super.getNewDrawableMotion()) {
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
        int i4 = 8;
        int i5 = 0;
        switch (this.T) {
            case 0:
                ((ta1) this.U).c0();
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
                pb6 pb6Var = (pb6) this.U;
                super.onMeasure(i, i2);
                J();
                int i6 = this.f;
                if (i6 != 0 && i6 < bm.M(20.0f)) {
                    pb6Var.G.clearFocus();
                    pb6Var.L.clearFocus();
                }
                FrameLayout frameLayout = pb6Var.I;
                if (this.f <= bm.M(20.0f)) {
                    i4 = 0;
                }
                frameLayout.setVisibility(i4);
                return;
            case 5:
                nn6 nn6Var = (nn6) this.U;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) nn6Var.O.getLayoutParams();
                if (nn6Var.s1()) {
                    i3 = bm.M(226.0f);
                } else {
                    i3 = 0;
                }
                if (nn6Var.s1() && J() > bm.M(20.0f)) {
                    i3 -= J();
                }
                e41 e41Var = e41.x;
                if (e41Var != null && e41Var.m) {
                    super.onMeasure(i, i2);
                    marginLayoutParams.bottomMargin = k10.A(10.0f, e41.x.e.getMeasuredHeight() + bm.M(14.0f), i3);
                } else {
                    marginLayoutParams.bottomMargin = bm.M(14.0f) + i3;
                }
                if (!bm.R1()) {
                    i5 = bm.m;
                }
                ((ViewGroup.MarginLayoutParams) nn6Var.V.getLayoutParams()).topMargin = bm.M(16.0f) + i5;
                ((ViewGroup.MarginLayoutParams) nn6Var.X.getLayoutParams()).topMargin = bm.M(16.0f) + i5;
                ((ViewGroup.MarginLayoutParams) nn6Var.W.getLayoutParams()).topMargin = bm.M(16.0f) + i5;
                TextView textView = nn6Var.i0;
                if (textView != null) {
                    ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).topMargin = bm.M(16.0f) + i5;
                }
                if (nn6Var.p0.getMinimumHeight() != i5) {
                    nn6Var.p0.setMinimumHeight(i5);
                }
                if (J() > bm.M(20.0f) && nn6Var.c.getVisibility() != 8 && !bm.D1() && !nn6Var.b0) {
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
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((esb) this.U).c.getMeasuredHeight() + bm.M(24.0f));
                return;
        }
    }

    @Override
    public final void updateColors() {
        switch (this.T) {
            case 8:
                try {
                    ((tja) this.U).q0();
                    return;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            default:
                return;
        }
    }

    public ha1(Context context, jq5 jq5Var) {
        super(context, jq5Var);
        this.T = (byte) 3;
    }
}
