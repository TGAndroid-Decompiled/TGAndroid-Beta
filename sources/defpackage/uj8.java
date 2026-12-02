package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.Utilities;
public abstract class uj8 extends View {
    public Bitmap a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public float e;
    public float f;
    private Path h;
    public final Rect n;
    public final RectF r;
    public int s;
    public boolean w;
    public lv2 x;
    public float y;

    public uj8(Context context, Bitmap bitmap) {
        super(context);
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        Paint paint3 = new Paint(1);
        this.d = paint3;
        this.e = 0.5f;
        this.f = 0.5f;
        this.h = new Path();
        this.n = new Rect();
        this.r = new RectF();
        this.a = bitmap;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(ol.M(4.0f));
        paint.setColor(-1);
        paint2.setStyle(style);
        paint2.setStrokeWidth(ol.M(1.0f));
        paint2.setColor(-1711276033);
        paint3.setStyle(style);
        paint3.setStrokeWidth(ol.M(12.0f));
    }

    public final void a(boolean z) {
        if (this.w) {
            return;
        }
        this.w = true;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
        duration.setInterpolator(j63.f);
        duration.addUpdateListener(new mt7(this, (byte) 13));
        duration.addListener(new ai4((byte) 22, this, z));
        duration.start();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ((zn2) this).E.n1.e();
        this.a.recycle();
        this.a = null;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Bitmap bitmap;
        super.onDraw(canvas);
        float min = Math.min(getWidth(), getHeight()) * 0.2f;
        float width = this.e * getWidth();
        float height = this.f * getHeight();
        int round = Math.round(this.e * this.a.getWidth());
        int round2 = Math.round(this.f * this.a.getHeight());
        int pixel = this.a.getPixel(Utilities.j(round, bitmap.getWidth() - 1, 0), Utilities.j(round2, this.a.getHeight() - 1, 0));
        this.s = pixel;
        Paint paint = this.d;
        paint.setColor(pixel);
        float f = this.y;
        if (f != 0.0f && f != 1.0f) {
            RectF rectF = ol.P;
            rectF.set(width - min, height - min, width + min, height + min);
            canvas.saveLayerAlpha(rectF, (int) (this.y * 255.0f), 31);
        } else {
            canvas.save();
        }
        float f2 = (this.y * 0.5f) + 0.5f;
        canvas.scale(f2, f2, width, height);
        this.h.rewind();
        Path path = this.h;
        Path.Direction direction = Path.Direction.CW;
        path.addCircle(width, height, min, direction);
        canvas.clipPath(this.h);
        Rect rect = this.n;
        rect.set(round - 4, round2 - 4, round + 4, round2 + 4);
        RectF rectF2 = this.r;
        rectF2.set(width - min, height - min, width + min, height + min);
        canvas.drawBitmap(this.a, rect, rectF2, (Paint) null);
        float strokeWidth = min - (paint.getStrokeWidth() / 2.0f);
        canvas.drawCircle(width, height, strokeWidth, paint);
        float strokeWidth2 = strokeWidth - (paint.getStrokeWidth() / 2.0f);
        Paint paint2 = this.b;
        float strokeWidth3 = strokeWidth2 - (paint2.getStrokeWidth() / 2.0f);
        canvas.drawCircle(width, height, strokeWidth3, paint2);
        float strokeWidth4 = strokeWidth3 - (paint2.getStrokeWidth() / 2.0f);
        this.h.rewind();
        this.h.addCircle(width, height, strokeWidth4, direction);
        canvas.clipPath(this.h);
        float f3 = (strokeWidth4 * 2.0f) / 8.0f;
        this.h.rewind();
        float f4 = -3.5f;
        for (float f5 = -3.5f; f5 < 4.5f; f5 += 1.0f) {
            float f6 = (f5 * f3) + width;
            this.h.moveTo(f6, height - strokeWidth4);
            this.h.lineTo(f6, height + strokeWidth4);
        }
        while (true) {
            int i = (f4 > 4.5f ? 1 : (f4 == 4.5f ? 0 : -1));
            Path path2 = this.h;
            if (i < 0) {
                float f7 = (f4 * f3) + height;
                path2.moveTo(width - strokeWidth4, f7);
                this.h.lineTo(width + strokeWidth4, f7);
                f4 += 1.0f;
            } else {
                canvas.drawPath(path2, this.c);
                float f8 = f3 / 2.0f;
                rectF2.set(width - f8, height - f8, width + f8, height + f8);
                canvas.drawRoundRect(rectF2, ol.M(1.0f), ol.M(1.0f), paint2);
                canvas.restore();
                return;
            }
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != 0 && i2 != 0 && i3 != 0 && i4 != 0 && isLaidOut()) {
            this.e = (i3 * this.e) / i;
            this.f = (i4 * this.f) / i2;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        return true;
                    }
                    a(false);
                    return true;
                }
                this.e = motionEvent.getX() / getWidth();
                this.f = motionEvent.getY() / getHeight();
                invalidate();
                return true;
            }
            a(true);
            return true;
        }
        this.e = motionEvent.getX() / getWidth();
        this.f = motionEvent.getY() / getHeight();
        invalidate();
        getParent().requestDisallowInterceptTouchEvent(true);
        return true;
    }

    public void setColorListener(lv2 lv2Var) {
        this.x = lv2Var;
    }
}
