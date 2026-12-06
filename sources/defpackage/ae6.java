package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.TextView;
public final class ae6 extends TextView {
    public int a;
    public final uo3 b;

    public ae6(Context context) {
        super(context);
        this.a = -1;
        this.b = new uo3((byte) 8);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i = this.a;
        if (i < 0) {
            if (getLayout() == null) {
                i = 0;
            } else {
                i = (int) getLayout().getLineWidth(0);
            }
            this.a = i;
        }
        if (i > ul.M(100.0f)) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
            super.onDraw(canvas);
            canvas.save();
            RectF rectF = ul.P;
            rectF.set(getWidth() - ul.M(15.0f), 0.0f, getWidth(), getHeight());
            this.b.r(canvas, rectF, 2, 1.0f);
            canvas.restore();
            canvas.restore();
            return;
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(ul.M(100.0f), Integer.MIN_VALUE), i2);
    }

    @Override
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        this.a = -1;
    }
}
