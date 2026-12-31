package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import org.telegram.ui.ActionBar.a;
public final class s47 extends TextView {
    public final byte a;

    public s47(Context context, byte b) {
        super(context);
        this.a = b;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 5:
                if (getPaddingLeft() > 0) {
                    canvas.drawCircle((getPaddingLeft() - pm.M(2.5f)) / 2.0f, pm.M(10.0f), pm.M(2.5f), getPaint());
                }
                super.dispatchDraw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final CharSequence getAccessibilityClassName() {
        switch (this.a) {
            case 4:
                return Button.class.getName();
            default:
                return super.getAccessibilityClassName();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(100.0f), Integer.MIN_VALUE));
                return;
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(100.0f), Integer.MIN_VALUE));
                return;
            case 6:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(pm.M(26.0f)), 1073741824));
                return;
            case 8:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(a.getCurrentActionBarHeight(), 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        switch (this.a) {
            case 0:
                super.setText(wx3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
                return;
            case 7:
                super.setText(wx3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
                return;
            case 9:
                super.setText(wx3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
                return;
            default:
                super.setText(charSequence, bufferType);
                return;
        }
    }
}
