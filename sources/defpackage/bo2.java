package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.MotionEvent;
import android.view.View;
public final class bo2 extends View {
    public final Paint a;
    public final Paint b;
    public float c;
    public final jo2 d;

    public bo2(jo2 jo2Var, Context context) {
        super(context);
        this.d = jo2Var;
        this.a = new Paint(1);
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(ol.M(3.0f));
    }

    public final void a() {
        this.a.setShader(new LinearGradient(0.0f, 0.0f, getWidth(), 0.0f, new int[]{0, this.d.l1}, (float[]) null, Shader.TileMode.CLAMP));
    }

    public final void b(float f) {
        float M = ol.M(6.0f);
        float a = zze.a(((f - M) + (ol.M(13.0f) - (this.b.getStrokeWidth() / 2.0f))) / (getWidth() - (M * 2.0f)), 0.0f, 1.0f);
        this.c = a;
        jo2 jo2Var = this.d;
        jo2Var.z0(lo2.o(jo2Var.l1, (int) (a * 255.0f)), 1);
        invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Path path;
        Path path2;
        Path path3;
        super.onDraw(canvas);
        float height = getHeight() / 2.0f;
        float M = ol.M(6.0f);
        RectF rectF = ol.P;
        float f = height - M;
        float f2 = height + M;
        rectF.set(M, f, getWidth() - M, f2);
        canvas.save();
        jo2 jo2Var = this.d;
        path = jo2Var.k1;
        path.rewind();
        path2 = jo2Var.k1;
        path2.addRoundRect(rectF, ol.M(16.0f), ol.M(16.0f), Path.Direction.CW);
        path3 = jo2Var.k1;
        canvas.clipPath(path3);
        e08.G1(canvas, rectF, ol.M(6.0f));
        canvas.restore();
        rectF.set(M, f, getWidth() - M, f2);
        canvas.drawRoundRect(rectF, ol.M(16.0f), ol.M(16.0f), this.a);
        float M2 = ol.M(13.0f);
        Paint paint = this.b;
        float strokeWidth = M2 - (paint.getStrokeWidth() / 2.0f);
        float max = Math.max(M + strokeWidth, (((getWidth() - (2.0f * M)) * this.c) + M) - strokeWidth);
        canvas.drawCircle(max, height, M2, paint);
        e08.H1(max, height, strokeWidth, lo2.o(jo2Var.l1, (int) (this.c * 255.0f)), canvas);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        a();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked == 3) {
                        getParent().requestDisallowInterceptTouchEvent(false);
                    }
                }
            } else {
                b(motionEvent.getX());
                getParent().requestDisallowInterceptTouchEvent(false);
            }
            return true;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        b(motionEvent.getX());
        return true;
    }
}
