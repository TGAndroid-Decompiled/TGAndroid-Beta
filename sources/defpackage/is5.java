package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextPaint;
import android.util.TypedValue;
import org.telegram.ui.Components.EditTextBoldCursor;
public class is5 extends EditTextBoldCursor {
    public final TextPaint Q1;
    public String R1;
    public final Rect S1;

    public is5(Context context) {
        super(context);
        TextPaint textPaint = new TextPaint(1);
        this.Q1 = textPaint;
        this.S1 = new Rect();
        textPaint.setColor(ord.v0(null, ord.B6, false));
    }

    public String getHintText() {
        return this.R1;
    }

    @Override
    public void onDraw(Canvas canvas) {
        float measureText;
        Rect rect;
        Canvas canvas2;
        if (this.R1 != null && length() < this.R1.length()) {
            int i = 0;
            float f = 0.0f;
            while (i < this.R1.length()) {
                int length = length();
                TextPaint textPaint = this.Q1;
                if (i < length) {
                    measureText = getPaint().measureText(getText(), i, i + 1);
                } else {
                    measureText = textPaint.measureText(this.R1, i, i + 1);
                }
                if (i < length()) {
                    f += measureText;
                    canvas2 = canvas;
                } else {
                    int color = textPaint.getColor();
                    canvas.save();
                    String str = this.R1;
                    textPaint.getTextBounds(str, 0, str.length(), this.S1);
                    B(i);
                    canvas2 = canvas;
                    canvas2.drawText(this.R1, i, i + 1, f, (rect.height() + getHeight()) / 2.0f, (Paint) textPaint);
                    f += measureText;
                    canvas2.restore();
                    textPaint.setColor(color);
                }
                i++;
                canvas = canvas2;
            }
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        invalidate();
    }

    public void setHintText(String str) {
        this.R1 = str;
        invalidate();
        setText(getText());
    }

    @Override
    public void setTextSize(int i, float f) {
        super.setTextSize(i, f);
        this.Q1.setTextSize(TypedValue.applyDimension(i, f, getResources().getDisplayMetrics()));
    }

    public void B(int i) {
    }
}
