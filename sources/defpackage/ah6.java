package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class ah6 extends View {
    public final Drawable a;
    public final Paint b;
    public final Paint c;
    public final gn d;
    public boolean e;

    public ah6(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        this.d = new gn(this, 0L, 320L, a73.h);
        cdf.a(this);
        this.a = context.getResources().getDrawable(2131231759).mutate();
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint2.setColor(-65536);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint.setStyle(style);
        paint.setColor(-1);
    }

    public final void a(boolean z, boolean z2) {
        if (this.e == z) {
            return;
        }
        this.e = z;
        if (!z2) {
            this.d.a(z);
        }
        invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float e = this.d.e(!this.e);
        int width = getWidth();
        Drawable drawable = this.a;
        drawable.setBounds((width - drawable.getIntrinsicWidth()) / 2, (getHeight() - drawable.getIntrinsicHeight()) / 2, (drawable.getIntrinsicWidth() + getWidth()) / 2, (drawable.getIntrinsicHeight() + getHeight()) / 2);
        Rect bounds = drawable.getBounds();
        float width2 = (bounds.width() * 0.325f) + bounds.left;
        float height = (bounds.height() * 0.152f) + bounds.top;
        float height2 = bounds.bottom - (bounds.height() * 0.152f);
        float width3 = bounds.right - (bounds.width() * 0.101f);
        int i = (e > 0.0f ? 1 : (e == 0.0f ? 0 : -1));
        if (i > 0) {
            Paint paint = this.c;
            paint.setStrokeWidth(bm.M(4.0f));
            canvas.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, 255, 31);
            drawable.draw(canvas);
            if (this.e) {
                canvas.drawLine(width3 - bm.M(4.0f), height2 - bm.M(4.0f), bm.V1(width3 - bm.M(4.0f), bm.M(4.0f) + width2, e), bm.V1(height2 - bm.M(4.0f), bm.M(4.0f) + height, e), paint);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.drawLine(width2 + bm.M(4.0f), height + bm.M(4.0f), bm.V1(bm.M(4.0f) + width2, width3 - bm.M(4.0f), e), bm.V1(bm.M(4.0f) + height, height2 - bm.M(4.0f), e), paint);
            }
            canvas2.restore();
        } else {
            canvas2 = canvas;
            drawable.draw(canvas2);
        }
        if (i > 0) {
            Paint paint2 = this.b;
            paint2.setStrokeWidth(bm.M(2.0f));
            if (this.e) {
                canvas2.drawLine(width3, height2, bm.V1(width3, width2, e), bm.V1(height2, height, e), paint2);
                return;
            }
            canvas.drawLine(width2, height, bm.V1(width2, width3, e), bm.V1(height, height2, e), paint2);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(bm.M(45.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(45.0f), 1073741824));
    }
}
