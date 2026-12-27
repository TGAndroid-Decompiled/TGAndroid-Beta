package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class b6 extends FrameLayout {
    public final byte a;

    public b6(Context context, int i, String str, CharSequence charSequence, krd krdVar) {
        super(context);
        this.a = (byte) 5;
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i2 = ord.A6;
        qsd.s(imageView, i2, krdVar, PorterDuff.Mode.SRC_IN);
        imageView.setImageResource(i);
        addView(imageView, tzg.d(24, 24.0f, 51, 0.0f, 5.0f, 18.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, tzg.d(-1, -2.0f, 55, 42.0f, 0.0f, 0.0f, 0.0f));
        pj6 pj6Var = new pj6(context, null);
        pj6Var.setTypeface(an.o());
        pj6Var.setTextSize(1, 14.0f);
        qsd.X(pj6Var, i2, krdVar);
        int i3 = ord.Rc;
        qsd.G(pj6Var, i3, krdVar);
        pj6Var.setText(str);
        linearLayout.addView(pj6Var, tzg.t(-1, -2, 55, 0, 0, 0, 2));
        pj6 pj6Var2 = new pj6(context, null);
        pj6Var2.setTextSize(1, 14.0f);
        qsd.X(pj6Var2, ord.s6, krdVar);
        qsd.G(pj6Var2, i3, krdVar);
        pj6Var2.setText(charSequence);
        linearLayout.addView(pj6Var2, tzg.t(-1, -2, 55, 0, 0, 0, 0));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 25:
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
            case 15:
                return false;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 29:
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final boolean hasOverlappingRendering() {
        switch (this.a) {
            case 28:
                return false;
            default:
                return super.hasOverlappingRendering();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                int intrinsicHeight = ord.c3.getIntrinsicHeight();
                ord.c3.setBounds(0, 0, getMeasuredWidth(), intrinsicHeight);
                ord.c3.draw(canvas);
                canvas.drawRect(0.0f, intrinsicHeight, getMeasuredWidth(), getMeasuredHeight(), ord.d2);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        switch (this.a) {
            case 0:
            case 14:
                return;
            case 23:
                super.onLayout(z, i, i2, i3, i4);
                if (getParent() instanceof View) {
                    float min = Math.min(((View) getParent()).getHeight() / getHeight(), 1.0f);
                    setPivotX(getWidth() / 2.0f);
                    if (((FrameLayout.LayoutParams) getLayoutParams()).gravity == 17) {
                        f = getHeight() / 2.0f;
                    } else {
                        f = 0.0f;
                    }
                    setPivotY(f);
                    setScaleX(min);
                    setScaleY(min);
                    return;
                }
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 0:
                setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
                return;
            case 1:
            case 3:
            case 6:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 22:
            case 23:
            case 24:
            case 25:
            default:
                super.onMeasure(i, i2);
                return;
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(50.0f), 1073741824));
                return;
            case 4:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(50.0f), 1073741824));
                return;
            case 5:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), an.M(325.0f)), View.MeasureSpec.getMode(i)), i2);
                return;
            case 7:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(58.0f), 1073741824));
                return;
            case 8:
                super.onMeasure(i, i2);
                return;
            case 9:
                super.onMeasure(i, i2);
                return;
            case 10:
                super.onMeasure(i, i2);
                return;
            case 11:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
                return;
            case 12:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(12.0f), 1073741824));
                return;
            case 13:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(86.0f), 1073741824));
                return;
            case 14:
                setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
                return;
            case 17:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(120.0f), 1073741824));
                return;
            case 21:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
                return;
            case 26:
                super.onMeasure(i, i2);
                setPivotY(getMeasuredHeight());
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 19:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final void setTranslationY(float f) {
        switch (this.a) {
            case 18:
                super.setTranslationY(f);
                setPadding(0, 0, (int) f, 0);
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public b6(int i, Context context, String str) {
        super(context);
        this.a = (byte) 22;
        setPadding(0, an.M(7.0f), 0, an.M(7.0f));
        ImageView l = kl4.l(context, i);
        l.setScaleType(ImageView.ScaleType.CENTER);
        int i2 = ord.d5;
        qsd.s(l, i2, null, PorterDuff.Mode.MULTIPLY);
        boolean z = qo6.a0;
        addView(l, tzg.d(24, 24.0f, (z ? 5 : 3) | 16, z ? 0.0f : 22.0f, 0.0f, z ? 22.0f : 0.0f, 0.0f));
        TextView textView = new TextView(context);
        qsd.X(textView, i2, null);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(qo6.a0 ? 5 : 3);
        textView.setText(str);
        boolean z2 = qo6.a0;
        addView(textView, tzg.d(-1, -2.0f, 23, z2 ? 0.0f : 61.0f, 0.0f, z2 ? 61.0f : 0.0f, 0.0f));
    }

    public b6(Context context, byte b) {
        super(context);
        this.a = b;
    }

    private final void a(boolean z, int i, int i2, int i3, int i4) {
    }

    private final void b(boolean z, int i, int i2, int i3, int i4) {
    }
}
