package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public class t1 extends LinearLayout {
    public final byte a;

    public t1(Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 12:
                super(context);
                setWillNotDraw(false);
                return;
            default:
                setOrientation(1);
                setPadding(nm.M(16.0f), nm.M(16.0f), nm.M(16.0f), nm.M(16.0f));
                TextView k = y69.k(context, 1, 14.0f);
                int i = yle.A6;
                ane.X(k, i, null);
                k.setTypeface(nm.o());
                k.setText(fj6.M0(2131754940, null));
                addView(k);
                TextView textView = new TextView(context);
                textView.setTextSize(1, 14.0f);
                ane.X(textView, i, null);
                textView.setText(nm.X2(fj6.M0(2131754942, null)));
                addView(textView, euh.q(-1, -2, 0.0f, 0, 0, 0, 0, 0));
                TextView textView2 = new TextView(context);
                textView2.setTextSize(1, 14.0f);
                ane.X(textView2, i, null);
                textView2.setText(nm.X2(fj6.M0(2131754941, null)));
                addView(textView2, euh.q(-1, -2, 0.0f, 0, 0, 24, 0, 0));
                return;
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 12:
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 12:
                super.onLayout(z, i, i2, i3, i4);
                if (getParent() instanceof m8a) {
                    ((m8a) getParent()).invalidate();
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
            case 1:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
                return;
            case 2:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
                return;
            case 3:
            case 7:
            case 8:
            case 9:
            case 11:
            case 12:
            default:
                super.onMeasure(i, i2);
                return;
            case 4:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
                return;
            case 5:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
                return;
            case 6:
                super.onMeasure(i, 0);
                return;
            case 10:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(nm.M(220.0f), View.MeasureSpec.getSize(i)), View.MeasureSpec.getMode(i)), i2);
                return;
            case 13:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(nm.M(400.0f), View.MeasureSpec.getSize(i)), 1073741824), i2);
                return;
            case 14:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), nm.M(600.0f)), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i2), nm.M(800.0f)), 1073741824));
                return;
            case 15:
                super.onMeasure(i, i2);
                setPivotY(0.0f);
                setPivotX(0.0f);
                return;
            case 16:
                super.onMeasure(i, i2);
                setPivotY(0.0f);
                setPivotX(getMeasuredWidth());
                return;
        }
    }

    public t1(byte b, Context context, boolean z) {
        super(context);
        this.a = b;
    }
}
