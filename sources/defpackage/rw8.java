package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class rw8 extends FrameLayout {
    public final byte a;

    public rw8(Context context, oh9 oh9Var, rtb rtbVar) {
        super(context);
        this.a = (byte) 3;
        LinearLayout j = cn9.j(context, 1);
        addView(j, sye.e(-1, -2, 23));
        af0 af0Var = new af0(context);
        af0Var.setImageDrawable(new k79(2131624317, ol.M(130.0f), ol.M(130.0f)));
        j.addView(af0Var, sye.r(130, 130, 17));
        TextView textView = new TextView(context);
        uub.X(textView, wtb.G6, rtbVar);
        textView.setTextSize(1, 17.0f);
        textView.setGravity(17);
        textView.setTypeface(ol.o());
        textView.setText(of6.M0(2131749950, null));
        j.addView(textView, sye.t(-2, -2, 17, 32, 12, 32, 9));
        ma6 ma6Var = new ma6(context, null);
        uub.X(ma6Var, wtb.A6, rtbVar);
        ma6Var.setTextSize(1, 14.0f);
        ma6Var.setGravity(17);
        ma6Var.setText(of6.M0(2131749951, null));
        ma6Var.setMaxWidth(ol.M(200.0f));
        j.addView(ma6Var, sye.t(-2, -2, 17, 32, 0, 32, 12));
        TextView textView2 = new TextView(context);
        int i = wtb.Fi;
        uub.X(textView2, i, rtbVar);
        eg0 Y = wtb.Y(wtb.p1(0.1f, wtb.v0(i, rtbVar)), 6, 6);
        qub K = uub.K(0.1f, i);
        textView2.setBackground(Y);
        uub.j(textView2, Y, null, K, rtbVar);
        textView2.setGravity(17);
        textView2.setText(of6.M0(2131749952, null));
        textView2.setPadding(ol.M(13.0f), 0, ol.M(13.0f), 0);
        d5f.a(textView2);
        j.addView(textView2, sye.t(-2, 27, 17, 32, 0, 32, 12));
        textView2.setOnClickListener(oh9Var);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 18:
                wtb.i3.setBounds(0, 0, getMeasuredWidth(), wtb.i3.getIntrinsicHeight());
                wtb.i3.draw(canvas);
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
            case 23:
                return false;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 10:
            case 23:
                return false;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 8:
                canvas.drawLine(0.0f, ol.M(40.0f), getMeasuredWidth(), ol.M(40.0f), wtb.j0);
                return;
            case 17:
                super.onDraw(canvas);
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, wtb.j0);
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
                            i9 = cn9.w(8.0f, getChildAt(i10).getMeasuredHeight(), i9);
                            i8 = 0;
                        }
                        getChildAt(i10).layout(i8, i9, getChildAt(i10).getMeasuredWidth() + i8, getChildAt(i10).getMeasuredHeight() + i9);
                        i8 = cn9.w(16.0f, getChildAt(i10).getMeasuredWidth(), i8);
                    }
                }
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        switch (this.a) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(View.MeasureSpec.getSize(i2), ol.M(60.0f)), View.MeasureSpec.getMode(i2)));
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 10:
            case 11:
            case 13:
            case 17:
            case 18:
            case 19:
            case 22:
            default:
                super.onMeasure(i, i2);
                return;
            case 6:
                super.onMeasure(i, np8.E(36.0f, View.MeasureSpec.getSize(i2), 1073741824));
                return;
            case 7:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(ol.M(300.0f), View.MeasureSpec.getSize(i) - ol.M(32.0f)), Integer.MIN_VALUE), i2);
                return;
            case 8:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), np8.E(48.0f, 1, 1073741824));
                return;
            case 9:
                super.onMeasure(i, i2);
                return;
            case 12:
                int size = View.MeasureSpec.getSize(i);
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
                int childCount = getChildCount();
                int i4 = 0;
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
                    i4 = ol.M(16.0f) + i3 + i6;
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
                            i10 = cn9.w(8.0f, getChildAt(i11).getMeasuredHeight(), i10);
                            i9 = 0;
                        }
                        i9 = cn9.w(16.0f, getChildAt(i11).getMeasuredWidth(), i9);
                        i8 = getChildAt(i11).getMeasuredHeight() + i10;
                    }
                }
                setMeasuredDimension(getMeasuredWidth(), i8);
                return;
            case 15:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(60.0f), 1073741824));
                return;
            case 16:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(60.0f), 1073741824));
                return;
            case 20:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
                return;
            case 21:
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824);
                measureChildren(makeMeasureSpec, i2);
                int i12 = 0;
                for (int i13 = 0; i13 < getChildCount(); i13++) {
                    i12 = Math.max(i12, getChildAt(i13).getMeasuredHeight());
                }
                super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(i12, 1073741824));
                return;
            case 23:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(ol.M(500.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(500.0f), 1073741824));
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 23:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    public rw8(qh5 qh5Var, Activity activity, int i, String str, CharSequence charSequence) {
        super(activity);
        int i2;
        float f;
        float f2;
        int i3;
        int i4;
        int i5;
        this.a = (byte) 5;
        boolean z = of6.a0;
        ImageView imageView = new ImageView(getContext());
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        int i6 = wtb.G6;
        uub.x(this, mutate, i6, qh5Var.H0, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        if (z) {
            i2 = 5;
            f = 0.0f;
        } else {
            i2 = 3;
            f = 27.0f;
        }
        addView(imageView, sye.d(24, 24.0f, i2, f, 6.0f, z ? 27.0f : 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        textView.setText(str);
        ig4.w(textView, i6, qh5Var.H0, 1, 14.0f);
        if (z) {
            i3 = 5;
            f2 = 27.0f;
        } else {
            f2 = 68.0f;
            i3 = 3;
        }
        addView(textView, sye.d(-2, -2.0f, i3, f2, 0.0f, z ? 68.0f : 27.0f, 0.0f));
        ma6 ma6Var = new ma6(getContext(), null);
        ma6Var.setText(charSequence);
        ma6Var.setTextSize(1, 14.0f);
        uub.X(ma6Var, wtb.Gj, qh5Var.H0);
        uub.G(ma6Var, wtb.Xc, qh5Var.H0);
        ma6Var.setLineSpacing(ol.M(2.0f), 1.0f);
        ma6Var.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
        if (z) {
            i5 = 5;
            i4 = 27;
        } else {
            i4 = 68;
            i5 = 3;
        }
        addView(ma6Var, sye.d(-2, -2.0f, i5, i4 - 4, 18.0f, (z ? 68 : 27) - 4, 0.0f));
    }

    public rw8(qh5 qh5Var, Context context, int i, String str, CharSequence charSequence) {
        super(context);
        float f;
        int i2;
        float f2;
        int i3;
        float f3;
        int i4;
        this.a = (byte) 4;
        boolean z = of6.a0;
        ImageView imageView = new ImageView(getContext());
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        int i5 = wtb.G6;
        uub.x(this, mutate, i5, qh5Var.H0, PorterDuff.Mode.SRC_IN);
        imageView.setImageDrawable(mutate);
        if (z) {
            f = 0.0f;
            i2 = 5;
        } else {
            f = 24.0f;
            i2 = 3;
        }
        addView(imageView, sye.d(24, 24.0f, i2, f, 8.0f, z ? 24.0f : 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        textView.setText(str);
        ig4.w(textView, i5, qh5Var.H0, 1, 15.0f);
        if (z) {
            f2 = 12.0f;
            i3 = 5;
        } else {
            f2 = 66.0f;
            i3 = 3;
        }
        addView(textView, sye.d(-2, -2.0f, i3, f2, 0.0f, z ? 66.0f : 12.0f, 0.0f));
        ma6 ma6Var = new ma6(getContext(), null);
        ma6Var.setText(charSequence);
        ma6Var.setTextSize(1, 14.0f);
        uub.X(ma6Var, wtb.Gj, qh5Var.H0);
        uub.G(ma6Var, wtb.q6, qh5Var.H0);
        ma6Var.setLineSpacing(ol.M(2.0f), 1.0f);
        ma6Var.setBreakStrategy(0);
        if (z) {
            f3 = 12.0f;
            i4 = 5;
        } else {
            f3 = 66.0f;
            i4 = 3;
        }
        addView(ma6Var, sye.d(-2, -2.0f, i4, f3, 21.0f, z ? 66.0f : 12.0f, 0.0f));
    }

    public rw8(Context context, byte b) {
        super(context);
        this.a = b;
    }

    public rw8(Context context) {
        super(context);
        this.a = (byte) 0;
        setPadding(ol.M(11.0f), ol.M(11.0f), ol.M(11.0f), ol.M(11.0f));
    }
}
