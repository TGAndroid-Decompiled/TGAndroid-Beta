package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextPaint;
import android.view.View;
import java.util.HashSet;
public final class bk6 extends View implements qrb {
    public final TextPaint a;
    public final Paint b;
    public final String c;
    public final Rect d;
    public View e;

    public bk6(Context context) {
        super(context);
        TextPaint textPaint = new TextPaint(1);
        this.a = textPaint;
        this.b = new Paint(1);
        this.d = new Rect();
        this.c = xd6.M0(2131748473, null);
        textPaint.setTextSize(hl.M(14.0f));
        updateColors();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        super.onDraw(canvas);
        View view = this.e;
        Rect rect = this.d;
        if (view != null) {
            M = ((((getWidth() - rect.width()) - hl.M(8.0f)) - this.e.getPaddingLeft()) - this.e.getPaddingRight()) / 2.0f;
        } else {
            M = hl.M(64.0f);
        }
        Paint paint = this.b;
        canvas.drawLine((((getWidth() - rect.width()) / 2.0f) - hl.M(8.0f)) - M, getHeight() / 2.0f, ((getWidth() - rect.width()) / 2.0f) - hl.M(8.0f), getHeight() / 2.0f, paint);
        canvas.drawLine(((rect.width() + getWidth()) / 2.0f) + hl.M(8.0f), getHeight() / 2.0f, ((rect.width() + getWidth()) / 2.0f) + hl.M(8.0f) + M, getHeight() / 2.0f, paint);
        int height = getHeight();
        canvas.drawText(this.c, (getWidth() - rect.width()) / 2.0f, (rect.height() + height) / 2.0f, this.a);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        View view = this.e;
        if (view != null) {
            i = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(view.getMeasuredWidth()), 1073741824);
        }
        super.onMeasure(i, i2);
        String str = this.c;
        this.a.getTextBounds(str, 0, str.length(), this.d);
    }

    public void setMeasureAfter(View view) {
        this.e = view;
    }

    @Override
    public final void updateColors() {
        this.a.setColor(xrb.w0(null, xrb.y6, false));
        this.b.setColor(xrb.w0(null, xrb.zj, false));
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
