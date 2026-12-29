package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
public final class ik extends od6 {
    public final byte P;

    public ik(Context context, ule uleVar, byte b) {
        super(context, uleVar);
        this.P = b;
    }

    @Override
    public final int a() {
        switch (this.P) {
            case 7:
                return 3;
            default:
                return super.a();
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.P) {
            case 5:
                if (getAlpha() < 0.95f) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 6:
                if (getAlpha() < 0.95f) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 7:
            default:
                return super.dispatchTouchEvent(motionEvent);
            case 8:
                if (getAlpha() < 0.9f) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.P) {
            case 9:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        switch (this.P) {
            case 0:
                super.setText(oz3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
                return;
            case 1:
                super.setText(oz3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
                return;
            case 2:
                super.setText(oz3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
                return;
            case 3:
                super.setText(oz3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
                return;
            case 4:
                super.setText(oz3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
                return;
            default:
                super.setText(charSequence, bufferType);
                return;
        }
    }
}
