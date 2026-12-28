package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.TextPaint;
import android.widget.TextView;
public final class u25 extends TextView {
    public int a;
    public float b;
    public Typeface c;
    public final Paint d;
    public int e;

    public u25(Context context) {
        super(context);
        this.a = -1;
        Paint paint = new Paint();
        this.d = paint;
        this.e = -1;
        setSingleLine();
        setEllipsize(null);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    @Override
    public final void draw(Canvas canvas) {
        Layout layout = getLayout();
        if (layout != null && layout.getLineCount() > 0 && layout.getLineWidth(0) > ((getWidth() - getPaddingLeft()) - getPaddingRight()) + 0.5f) {
            int width = getWidth();
            int height = getHeight();
            int M = nm.M(18.0f);
            int i = this.e;
            Paint paint = this.d;
            if (i != width) {
                this.e = width;
                paint.setShader(new LinearGradient(width - M, 0.0f, width, 0.0f, 0, -16777216, Shader.TileMode.CLAMP));
            }
            float f = width;
            float f2 = height;
            int saveLayer = canvas.saveLayer(0.0f, 0.0f, f, f2, null);
            super.draw(canvas);
            canvas.drawRect(width - M, 0.0f, f, f2, paint);
            canvas.restoreToCount(saveLayer);
            return;
        }
        super.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        TextPaint paint = getPaint();
        if (this.a < 0 || this.b != paint.getTextSize() || this.c != paint.getTypeface()) {
            this.b = paint.getTextSize();
            this.c = paint.getTypeface();
            this.a = (int) Math.ceil((paint.measureText("abcdefghijklmnopqrstuvwxyz") / 26.0f) * 11.0f);
        }
        int paddingRight = getPaddingRight() + getPaddingLeft() + this.a;
        if (getMeasuredWidth() > paddingRight) {
            setMeasuredDimension(paddingRight, getMeasuredHeight());
        }
    }
}
