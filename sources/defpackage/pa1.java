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
public final class pa1 extends zua {
    public final byte a0;
    public Object b0;

    public pa1(byte b, Context context, Object obj) {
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
                if (view instanceof t54) {
                    ViewGroup.LayoutParams layoutParams = ((t54) view).getLayoutParams();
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
                zja zjaVar = (zja) this.b0;
                zjaVar.x0();
                super.dispatchDraw(canvas);
                zja.h0(zjaVar).g();
                if (!zjaVar.R) {
                    nm.P(canvas, this, zjaVar.getThemedColor(aje.X5), zjaVar.g0, 1.0f);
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
                if (motionEvent.getY() < ((qb7) this.b0).a0) {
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
                if (fna.B0) {
                    int v0 = aje.v0(null, aje.oa, false);
                    ColorDrawable colorDrawable = (ColorDrawable) this.b0;
                    if (colorDrawable == null || colorDrawable.getColor() != v0) {
                        this.b0 = new ColorDrawable(v0);
                    }
                    return (ColorDrawable) this.b0;
                }
                return super.getNewDrawable();
            case 6:
                Drawable m = ((wv1) ((qb7) this.b0).g0.J).m();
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
                if (!fna.B0 && super.getNewDrawableMotion()) {
                    return true;
                }
                return false;
            default:
                return super.getNewDrawableMotion();
        }
    }

    @Override
    public final void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pa1.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4 = 0;
        switch (this.a0) {
            case 0:
                ((za1) this.b0).k0();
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
                sc6 sc6Var = (sc6) this.b0;
                super.onMeasure(i, i2);
                J();
                int i5 = this.f;
                if (i5 != 0 && i5 < nm.M(20.0f)) {
                    sc6Var.J.clearFocus();
                    sc6Var.O.clearFocus();
                }
                FrameLayout frameLayout = sc6Var.L;
                if (this.f > nm.M(20.0f)) {
                    i4 = 8;
                }
                frameLayout.setVisibility(i4);
                return;
            case 5:
                po6 po6Var = (po6) this.b0;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) po6Var.R.getLayoutParams();
                if (po6Var.H1()) {
                    i3 = nm.M(226.0f);
                } else {
                    i3 = 0;
                }
                if (po6Var.H1() && J() > nm.M(20.0f)) {
                    i3 -= J();
                }
                n41 n41Var = n41.x;
                if (n41Var != null && n41Var.m) {
                    super.onMeasure(i, i2);
                    marginLayoutParams.bottomMargin = mq1.h(10.0f, n41.x.e.getMeasuredHeight() + nm.M(14.0f), i3);
                } else {
                    marginLayoutParams.bottomMargin = nm.M(14.0f) + i3;
                }
                if (!nm.S1()) {
                    i4 = nm.m;
                }
                ((ViewGroup.MarginLayoutParams) po6Var.Y.getLayoutParams()).topMargin = nm.M(16.0f) + i4;
                ((ViewGroup.MarginLayoutParams) po6Var.a0.getLayoutParams()).topMargin = nm.M(16.0f) + i4;
                ((ViewGroup.MarginLayoutParams) po6Var.Z.getLayoutParams()).topMargin = nm.M(16.0f) + i4;
                TextView textView = po6Var.l0;
                if (textView != null) {
                    ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).topMargin = nm.M(16.0f) + i4;
                }
                if (po6Var.s0.getMinimumHeight() != i4) {
                    po6Var.s0.setMinimumHeight(i4);
                }
                if (J() > nm.M(20.0f) && po6Var.c.getVisibility() != 8 && !nm.E1() && !po6Var.e0) {
                    ValueAnimator valueAnimator = po6Var.d;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    po6Var.c.setVisibility(8);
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
                if (J() <= nm.M(20.0f)) {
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
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(nm.M(10.0f), nm.M(2.0f) + i6), 1073741824));
                        }
                    }
                }
                return;
            case 9:
                super.onMeasure(i, i2);
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((tee) this.b0).c.getMeasuredHeight() + nm.M(24.0f));
                return;
            case 10:
                int size3 = View.MeasureSpec.getSize(i);
                int size4 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size3, size4);
                q2f q2fVar = (q2f) this.b0;
                if (q2fVar.e0.getVisibility() != 8 && J() < nm.M(20.0f)) {
                    size4 -= nm.M(230.0f) + q2f.k0(q2fVar).d;
                }
                q2fVar.w.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(size4, 1073741824));
                q2fVar.e0.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(230.0f), 1073741824));
                for (int i8 = 0; i8 < getChildCount(); i8++) {
                    View childAt2 = getChildAt(i8);
                    if (childAt2 != q2fVar.w && childAt2 != q2fVar.e0 && childAt2.getVisibility() != 8) {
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
                    ((zja) this.b0).y0();
                    return;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            default:
                return;
        }
    }

    public pa1(Context context, jr5 jr5Var) {
        super(context, jr5Var);
        this.a0 = (byte) 3;
    }
}
