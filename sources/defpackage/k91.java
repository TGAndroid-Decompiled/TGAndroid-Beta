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
public final class k91 extends wra {
    public final byte m0;
    public Object n0;

    public k91(byte b, Context context, Object obj) {
        super(context, null);
        this.m0 = b;
        this.n0 = obj;
    }

    @Override
    public final boolean O() {
        switch (this.m0) {
            case 3:
            case 9:
                return false;
            default:
                return super.O();
        }
    }

    @Override
    public final boolean P() {
        switch (this.m0) {
            case 9:
                return false;
            default:
                return super.P();
        }
    }

    @Override
    public final void addView(View view) {
        switch (this.m0) {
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
        switch (this.m0) {
            case 8:
                rga rgaVar = (rga) this.n0;
                rgaVar.p0();
                super.dispatchDraw(canvas);
                rga.Z(rgaVar).g();
                if (!rgaVar.O) {
                    gl.P(canvas, this, rgaVar.getThemedColor(etb.d6), rgaVar.d0, 1.0f);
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
        switch (this.m0) {
            case 6:
                if (motionEvent.getY() < ((v87) this.n0).U) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final Drawable getNewDrawable() {
        switch (this.m0) {
            case 3:
                if (wja.D0) {
                    int w0 = etb.w0(null, etb.ua, false);
                    ColorDrawable colorDrawable = (ColorDrawable) this.n0;
                    if (colorDrawable == null || colorDrawable.getColor() != w0) {
                        this.n0 = new ColorDrawable(w0);
                    }
                    return (ColorDrawable) this.n0;
                }
                return super.getNewDrawable();
            case 6:
                Drawable l = ((mv1) ((v87) this.n0).d0.G).l();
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
        switch (this.m0) {
            case 3:
                if (!wja.D0 && super.getNewDrawableMotion()) {
                    return true;
                }
                return false;
            default:
                return super.getNewDrawableMotion();
        }
    }

    @Override
    public final atb getResourceProvider() {
        switch (this.m0) {
            case 9:
                return ((wob) this.n0).c;
            default:
                return super.getResourceProvider();
        }
    }

    @Override
    public final void onLayout(boolean r18, int r19, int r20, int r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k91.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4 = 8;
        int i5 = 0;
        switch (this.m0) {
            case 0:
                ((w91) this.n0).c0();
                super.onMeasure(i, i2);
                return;
            case 1:
                ContactsActivity contactsActivity = (ContactsActivity) this.n0;
                measureChildWithMargins(ContactsActivity.a0(contactsActivity), i, 0, i2, 0);
                ((ViewGroup.MarginLayoutParams) contactsActivity.c.getLayoutParams()).topMargin = ContactsActivity.b0(contactsActivity).getMeasuredHeight();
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
                y86 y86Var = (y86) this.n0;
                super.onMeasure(i, i2);
                Q();
                int i6 = this.f;
                if (i6 != 0 && i6 < gl.M(20.0f)) {
                    y86Var.G.clearFocus();
                    y86Var.L.clearFocus();
                }
                FrameLayout frameLayout = y86Var.I;
                if (this.f <= gl.M(20.0f)) {
                    i4 = 0;
                }
                frameLayout.setVisibility(i4);
                return;
            case 5:
                xk6 xk6Var = (xk6) this.n0;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) xk6Var.O.getLayoutParams();
                if (xk6Var.s1()) {
                    i3 = gl.M(226.0f);
                } else {
                    i3 = 0;
                }
                if (xk6Var.s1() && Q() > gl.M(20.0f)) {
                    i3 -= Q();
                }
                h31 h31Var = h31.x;
                if (h31Var != null && h31Var.m) {
                    super.onMeasure(i, i2);
                    marginLayoutParams.bottomMargin = m00.A(10.0f, h31.x.e.getMeasuredHeight() + gl.M(14.0f), i3);
                } else {
                    marginLayoutParams.bottomMargin = gl.M(14.0f) + i3;
                }
                if (!gl.P1()) {
                    i5 = gl.m;
                }
                ((ViewGroup.MarginLayoutParams) xk6Var.V.getLayoutParams()).topMargin = gl.M(16.0f) + i5;
                ((ViewGroup.MarginLayoutParams) xk6Var.X.getLayoutParams()).topMargin = gl.M(16.0f) + i5;
                ((ViewGroup.MarginLayoutParams) xk6Var.W.getLayoutParams()).topMargin = gl.M(16.0f) + i5;
                TextView textView = xk6Var.g0;
                if (textView != null) {
                    ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).topMargin = gl.M(16.0f) + i5;
                }
                if (xk6Var.n0.getMinimumHeight() != i5) {
                    xk6Var.n0.setMinimumHeight(i5);
                }
                if (Q() > gl.M(20.0f) && xk6Var.c.getVisibility() != 8 && !gl.B1() && !xk6Var.b0) {
                    ValueAnimator valueAnimator = xk6Var.d;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    xk6Var.c.setVisibility(8);
                }
                super.onMeasure(i, i2);
                return;
            case 7:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) this.n0;
                View.MeasureSpec.getMode(i);
                View.MeasureSpec.getMode(i2);
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                if (Q() <= gl.M(20.0f)) {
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
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(gl.M(10.0f), gl.M(2.0f) + i7), 1073741824));
                        }
                    }
                }
                return;
            case 9:
                super.onMeasure(i, i2);
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((wob) this.n0).d.getMeasuredHeight() + gl.M(24.0f));
                return;
        }
    }

    @Override
    public final void updateColors() {
        switch (this.m0) {
            case 8:
                try {
                    ((rga) this.n0).q0();
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            default:
                return;
        }
    }

    public k91(Context context, wn5 wn5Var) {
        super(context, wn5Var);
        this.m0 = (byte) 3;
    }
}
