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
public class e09 extends FrameLayout {
    public final byte a;

    public e09(Context context, dl9 dl9Var, rxb rxbVar) {
        super(context);
        this.a = (byte) 3;
        LinearLayout i = ms9.i(context, 1);
        addView(i, x2f.e(-1, -2, 23));
        mf0 mf0Var = new mf0(context);
        mf0Var.setImageDrawable(new ab9(2131624318, bm.M(130.0f), bm.M(130.0f)));
        i.addView(mf0Var, x2f.r(130, 130, 17));
        TextView textView = new TextView(context);
        xyb.X(textView, vxb.A6, rxbVar);
        textView.setTextSize(1, 17.0f);
        textView.setGravity(17);
        textView.setTypeface(bm.o());
        textView.setText(fi6.M0(2131749948, null));
        i.addView(textView, x2f.t(-2, -2, 17, 32, 12, 32, 9));
        dd6 dd6Var = new dd6(context, null);
        xyb.X(dd6Var, vxb.u6, rxbVar);
        dd6Var.setTextSize(1, 14.0f);
        dd6Var.setGravity(17);
        dd6Var.setText(fi6.M0(2131749949, null));
        dd6Var.setMaxWidth(bm.M(200.0f));
        i.addView(dd6Var, x2f.t(-2, -2, 17, 32, 0, 32, 12));
        TextView textView2 = new TextView(context);
        int i2 = vxb.xi;
        xyb.X(textView2, i2, rxbVar);
        tv9 V = vxb.V(vxb.p1(0.1f, vxb.u0(i2, rxbVar)), 6, 6);
        tyb K = xyb.K(0.1f, i2);
        textView2.setBackground(V);
        xyb.j(textView2, V, null, K, rxbVar);
        textView2.setGravity(17);
        textView2.setText(fi6.M0(2131749950, null));
        textView2.setPadding(bm.M(13.0f), 0, bm.M(13.0f), 0);
        h9f.a(textView2);
        i.addView(textView2, x2f.t(-2, 27, 17, 32, 0, 32, 12));
        textView2.setOnClickListener(dl9Var);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 18:
                vxb.c3.setBounds(0, 0, getMeasuredWidth(), vxb.c3.getIntrinsicHeight());
                vxb.c3.draw(canvas);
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
                canvas.drawLine(0.0f, bm.M(40.0f), getMeasuredWidth(), bm.M(40.0f), vxb.h0);
                return;
            case 17:
                super.onDraw(canvas);
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, vxb.h0);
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
                            i9 = ms9.v(8.0f, getChildAt(i10).getMeasuredHeight(), i9);
                            i8 = 0;
                        }
                        getChildAt(i10).layout(i8, i9, getChildAt(i10).getMeasuredWidth() + i8, getChildAt(i10).getMeasuredHeight() + i9);
                        i8 = ms9.v(16.0f, getChildAt(i10).getMeasuredWidth(), i8);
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
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(View.MeasureSpec.getSize(i2), bm.M(60.0f)), View.MeasureSpec.getMode(i2)));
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
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(36.0f) + View.MeasureSpec.getSize(i2), 1073741824));
                return;
            case 7:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(300.0f), View.MeasureSpec.getSize(i) - bm.M(32.0f)), Integer.MIN_VALUE), i2);
                return;
            case 8:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f) + 1, 1073741824));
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
                    i4 = bm.M(16.0f) + i3 + i6;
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
                            i10 = ms9.v(8.0f, getChildAt(i11).getMeasuredHeight(), i10);
                            i9 = 0;
                        }
                        i9 = ms9.v(16.0f, getChildAt(i11).getMeasuredWidth(), i9);
                        i8 = getChildAt(i11).getMeasuredHeight() + i10;
                    }
                }
                setMeasuredDimension(getMeasuredWidth(), i8);
                return;
            case 15:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(60.0f), 1073741824));
                return;
            case 16:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(60.0f), 1073741824));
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
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(bm.M(500.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(500.0f), 1073741824));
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

    public e09(ek5 ek5Var, Activity activity, int i, String str, CharSequence charSequence) {
        super(activity);
        int i2;
        float f;
        float f2;
        int i3;
        int i4;
        int i5;
        this.a = (byte) 5;
        boolean z = fi6.a0;
        ImageView imageView = new ImageView(getContext());
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        int i6 = vxb.A6;
        xyb.x(this, mutate, i6, ek5Var.H0, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        if (z) {
            i2 = 5;
            f = 0.0f;
        } else {
            i2 = 3;
            f = 27.0f;
        }
        addView(imageView, x2f.d(24, 24.0f, i2, f, 6.0f, z ? 27.0f : 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        textView.setText(str);
        zu2.s(textView, i6, ek5Var.H0, 1, 14.0f);
        if (z) {
            i3 = 5;
            f2 = 27.0f;
        } else {
            f2 = 68.0f;
            i3 = 3;
        }
        addView(textView, x2f.d(-2, -2.0f, i3, f2, 0.0f, z ? 68.0f : 27.0f, 0.0f));
        dd6 dd6Var = new dd6(getContext(), null);
        dd6Var.setText(charSequence);
        dd6Var.setTextSize(1, 14.0f);
        xyb.X(dd6Var, vxb.yj, ek5Var.H0);
        xyb.G(dd6Var, vxb.Rc, ek5Var.H0);
        dd6Var.setLineSpacing(bm.M(2.0f), 1.0f);
        dd6Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        if (z) {
            i5 = 5;
            i4 = 27;
        } else {
            i4 = 68;
            i5 = 3;
        }
        addView(dd6Var, x2f.d(-2, -2.0f, i5, i4 - 4, 18.0f, (z ? 68 : 27) - 4, 0.0f));
    }

    public e09(ek5 ek5Var, Context context, int i, String str, CharSequence charSequence) {
        super(context);
        float f;
        int i2;
        float f2;
        int i3;
        float f3;
        int i4;
        this.a = (byte) 4;
        boolean z = fi6.a0;
        ImageView imageView = new ImageView(getContext());
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        int i5 = vxb.A6;
        xyb.x(this, mutate, i5, ek5Var.H0, PorterDuff.Mode.SRC_IN);
        imageView.setImageDrawable(mutate);
        if (z) {
            f = 0.0f;
            i2 = 5;
        } else {
            f = 24.0f;
            i2 = 3;
        }
        addView(imageView, x2f.d(24, 24.0f, i2, f, 8.0f, z ? 24.0f : 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        textView.setText(str);
        zu2.s(textView, i5, ek5Var.H0, 1, 15.0f);
        if (z) {
            f2 = 12.0f;
            i3 = 5;
        } else {
            f2 = 66.0f;
            i3 = 3;
        }
        addView(textView, x2f.d(-2, -2.0f, i3, f2, 0.0f, z ? 66.0f : 12.0f, 0.0f));
        dd6 dd6Var = new dd6(getContext(), null);
        dd6Var.setText(charSequence);
        dd6Var.setTextSize(1, 14.0f);
        xyb.X(dd6Var, vxb.yj, ek5Var.H0);
        xyb.G(dd6Var, vxb.k6, ek5Var.H0);
        dd6Var.setLineSpacing(bm.M(2.0f), 1.0f);
        dd6Var.setBreakStrategy(0);
        if (z) {
            f3 = 12.0f;
            i4 = 5;
        } else {
            f3 = 66.0f;
            i4 = 3;
        }
        addView(dd6Var, x2f.d(-2, -2.0f, i4, f3, 21.0f, z ? 66.0f : 12.0f, 0.0f));
    }

    public e09(Context context, byte b) {
        super(context);
        this.a = b;
    }

    public e09(Context context) {
        super(context);
        this.a = (byte) 0;
        setPadding(bm.M(11.0f), bm.M(11.0f), bm.M(11.0f), bm.M(11.0f));
    }
}
