package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
public class k79 extends FrameLayout {
    public final byte a;

    public k79(zp5 zp5Var, Activity activity, int i, String str, CharSequence charSequence) {
        super(activity);
        int i2;
        float f;
        float f2;
        float f3;
        int i3;
        float f4;
        int i4;
        int i5;
        this.a = (byte) 5;
        boolean z = qo6.a0;
        ImageView imageView = new ImageView(getContext());
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        int i6 = ord.A6;
        qsd.x(this, mutate, i6, zp5Var.K0, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        if (z) {
            i2 = 5;
            f = 0.0f;
        } else {
            i2 = 3;
            f = 27.0f;
        }
        if (z) {
            f2 = 27.0f;
        } else {
            f2 = 0.0f;
        }
        addView(imageView, tzg.d(24, 24.0f, i2, f, 6.0f, f2, 0.0f));
        TextView textView = new TextView(getContext());
        textView.setText(str);
        kl4.w(textView, i6, zp5Var.K0, 1, 14.0f);
        if (z) {
            i3 = 5;
            f3 = 27.0f;
        } else {
            f3 = 68.0f;
            i3 = 3;
        }
        if (z) {
            f4 = 68.0f;
        } else {
            f4 = 27.0f;
        }
        addView(textView, tzg.d(-2, -2.0f, i3, f3, 0.0f, f4, 0.0f));
        pj6 pj6Var = new pj6(getContext(), null);
        pj6Var.setText(charSequence);
        pj6Var.setTextSize(1, 14.0f);
        qsd.X(pj6Var, ord.yj, zp5Var.K0);
        qsd.G(pj6Var, ord.Rc, zp5Var.K0);
        pj6Var.setLineSpacing(an.M(2.0f), 1.0f);
        pj6Var.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
        if (z) {
            i5 = 5;
            i4 = 27;
        } else {
            i4 = 68;
            i5 = 3;
        }
        addView(pj6Var, tzg.d(-2, -2.0f, i5, i4 - 4, 18.0f, (z ? 68 : 27) - 4, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 18:
                ord.c3.setBounds(0, 0, getMeasuredWidth(), ord.c3.getIntrinsicHeight());
                ord.c3.draw(canvas);
                super.dispatchDraw(canvas);
                return;
            case 19:
                super.dispatchDraw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 24:
                return false;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 10:
            case 24:
                return false;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 22:
                super.onAttachedToWindow();
                ((ViewGroup) getParent()).setClipChildren(false);
                return;
            default:
                super.onAttachedToWindow();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                int intrinsicHeight = ord.c3.getIntrinsicHeight();
                ord.c3.setBounds(0, 0, getMeasuredWidth(), intrinsicHeight);
                ord.c3.draw(canvas);
                canvas.drawRect(0.0f, intrinsicHeight, getMeasuredWidth(), getMeasuredHeight(), ord.d2);
                return;
            case 8:
                canvas.drawLine(0.0f, an.M(40.0f), getMeasuredWidth(), an.M(40.0f), ord.h0);
                return;
            case 17:
                super.onDraw(canvas);
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, ord.h0);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 13:
                getParent().requestDisallowInterceptTouchEvent(true);
                return true;
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 12:
                int childCount = getChildCount();
                int i5 = 0;
                int i6 = 0;
                for (int i7 = 0; i7 < childCount; i7++) {
                    if (getChildAt(i7).getMeasuredWidth() + i5 > getMeasuredWidth()) {
                        i6 += getChildAt(i7).getMeasuredHeight();
                        i5 = 0;
                    }
                    getChildAt(i7).layout(i5, i6, getChildAt(i7).getMeasuredWidth() + i5, getChildAt(i7).getMeasuredHeight() + i6);
                    i5 += getChildAt(i7).getMeasuredWidth();
                }
                return;
            case 13:
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 14:
                int childCount2 = getChildCount();
                int i8 = 0;
                int i9 = 0;
                for (int i10 = 0; i10 < childCount2; i10++) {
                    if (getChildAt(i10).getVisibility() != 8) {
                        if (getChildAt(i10).getMeasuredWidth() + i8 > getMeasuredWidth()) {
                            i9 = de9.v(8.0f, getChildAt(i10).getMeasuredHeight(), i9);
                            i8 = 0;
                        }
                        getChildAt(i10).layout(i8, i9, getChildAt(i10).getMeasuredWidth() + i8, getChildAt(i10).getMeasuredHeight() + i9);
                        i8 = de9.v(16.0f, getChildAt(i10).getMeasuredWidth(), i8);
                    }
                }
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4 = 0;
        switch (this.a) {
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(View.MeasureSpec.getSize(i2), an.M(60.0f)), View.MeasureSpec.getMode(i2)));
                return;
            case 3:
            case 4:
            case 5:
            case 10:
            case 11:
            case 13:
            case 17:
            case 18:
            case 19:
            case 23:
            default:
                super.onMeasure(i, i2);
                return;
            case 6:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(36.0f) + View.MeasureSpec.getSize(i2), 1073741824));
                return;
            case 7:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(an.M(300.0f), View.MeasureSpec.getSize(i) - an.M(32.0f)), Integer.MIN_VALUE), i2);
                return;
            case 8:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(48.0f) + 1, 1073741824));
                return;
            case 9:
                super.onMeasure(i, i2);
                return;
            case 12:
                int size = View.MeasureSpec.getSize(i);
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
                int childCount = getChildCount();
                if (childCount > 0) {
                    i3 = getChildAt(0).getMeasuredHeight();
                } else {
                    i3 = 0;
                }
                int i5 = 0;
                int i6 = 0;
                for (int i7 = 0; i7 < childCount; i7++) {
                    if (getChildAt(i7).getMeasuredWidth() + i5 > size) {
                        i6 += getChildAt(i7).getMeasuredHeight();
                        i5 = 0;
                    }
                    i5 += getChildAt(i7).getMeasuredWidth();
                }
                int measuredWidth = getMeasuredWidth();
                if (getChildCount() != 0) {
                    i4 = an.M(16.0f) + i3 + i6;
                }
                setMeasuredDimension(measuredWidth, i4);
                return;
            case 14:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
                int childCount2 = getChildCount();
                int i8 = 0;
                int i9 = 0;
                int i10 = 0;
                for (int i11 = 0; i11 < childCount2; i11++) {
                    if (getChildAt(i11).getVisibility() != 8) {
                        if (getChildAt(i11).getMeasuredWidth() + i9 > View.MeasureSpec.getSize(i)) {
                            i10 = de9.v(8.0f, getChildAt(i11).getMeasuredHeight(), i10);
                            i9 = 0;
                        }
                        i9 = de9.v(16.0f, getChildAt(i11).getMeasuredWidth(), i9);
                        i8 = getChildAt(i11).getMeasuredHeight() + i10;
                    }
                }
                setMeasuredDimension(getMeasuredWidth(), i8);
                return;
            case 15:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(60.0f), 1073741824));
                return;
            case 16:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(60.0f), 1073741824));
                return;
            case 20:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
                return;
            case 21:
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824);
                measureChildren(makeMeasureSpec, i2);
                int i12 = 0;
                while (i4 < getChildCount()) {
                    i12 = Math.max(i12, getChildAt(i4).getMeasuredHeight());
                    i4++;
                }
                super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(i12, 1073741824));
                return;
            case 22:
                View view = (View) getParent();
                if (view != null) {
                    i4 = view.getPaddingRight() + view.getPaddingLeft();
                }
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i) - i4, 1073741824), i2);
                return;
            case 24:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(an.M(500.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(500.0f), 1073741824));
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 24:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    public k79(Context context, byte b) {
        super(context);
        this.a = b;
    }

    public k79(zp5 zp5Var, Context context, int i, String str, CharSequence charSequence) {
        super(context);
        float f;
        int i2;
        float f2;
        int i3;
        float f3;
        int i4;
        this.a = (byte) 4;
        boolean z = qo6.a0;
        ImageView imageView = new ImageView(getContext());
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        int i5 = ord.A6;
        qsd.x(this, mutate, i5, zp5Var.K0, PorterDuff.Mode.SRC_IN);
        imageView.setImageDrawable(mutate);
        if (z) {
            f = 0.0f;
            i2 = 5;
        } else {
            f = 24.0f;
            i2 = 3;
        }
        addView(imageView, tzg.d(24, 24.0f, i2, f, 8.0f, z ? 24.0f : 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        textView.setText(str);
        kl4.w(textView, i5, zp5Var.K0, 1, 15.0f);
        if (z) {
            f2 = 12.0f;
            i3 = 5;
        } else {
            f2 = 66.0f;
            i3 = 3;
        }
        addView(textView, tzg.d(-2, -2.0f, i3, f2, 0.0f, z ? 66.0f : 12.0f, 0.0f));
        pj6 pj6Var = new pj6(getContext(), null);
        pj6Var.setText(charSequence);
        pj6Var.setTextSize(1, 14.0f);
        qsd.X(pj6Var, ord.yj, zp5Var.K0);
        qsd.G(pj6Var, ord.k6, zp5Var.K0);
        pj6Var.setLineSpacing(an.M(2.0f), 1.0f);
        pj6Var.setBreakStrategy(0);
        if (z) {
            f3 = 12.0f;
            i4 = 5;
        } else {
            f3 = 66.0f;
            i4 = 3;
        }
        addView(pj6Var, tzg.d(-2, -2.0f, i4, f3, 21.0f, z ? 66.0f : 12.0f, 0.0f));
    }

    public k79(Context context) {
        super(context);
        this.a = (byte) 1;
        setPadding(an.M(11.0f), an.M(11.0f), an.M(11.0f), an.M(11.0f));
    }
}
