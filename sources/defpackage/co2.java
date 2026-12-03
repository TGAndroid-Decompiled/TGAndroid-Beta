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
public final class co2 extends View {
    public final Paint a;
    public final Paint b;
    public float c;
    public final ko2 d;

    public co2(ko2 ko2Var, Context context) {
        super(context);
        this.d = ko2Var;
        this.a = new Paint(1);
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(pl.M(3.0f));
    }

    public final void a() {
        this.a.setShader(new LinearGradient(0.0f, 0.0f, getWidth(), 0.0f, new int[]{0, this.d.l1}, (float[]) null, Shader.TileMode.CLAMP));
    }

    public final void b(float f) {
        float M = pl.M(6.0f);
        float a = yze.a(((f - M) + (pl.M(13.0f) - (this.b.getStrokeWidth() / 2.0f))) / (getWidth() - (M * 2.0f)), 0.0f, 1.0f);
        this.c = a;
        ko2 ko2Var = this.d;
        ko2Var.z0(mo2.o(ko2Var.l1, (int) (a * 255.0f)), 1);
        invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Path path;
        Path path2;
        Path path3;
        super.onDraw(canvas);
        float height = getHeight() / 2.0f;
        float M = pl.M(6.0f);
        RectF rectF = pl.P;
        float f = height - M;
        float f2 = height + M;
        rectF.set(M, f, getWidth() - M, f2);
        canvas.save();
        ko2 ko2Var = this.d;
        path = ko2Var.k1;
        path.rewind();
        path2 = ko2Var.k1;
        path2.addRoundRect(rectF, pl.M(16.0f), pl.M(16.0f), Path.Direction.CW);
        path3 = ko2Var.k1;
        canvas.clipPath(path3);
        e08.G1(canvas, rectF, pl.M(6.0f));
        canvas.restore();
        rectF.set(M, f, getWidth() - M, f2);
        canvas.drawRoundRect(rectF, pl.M(16.0f), pl.M(16.0f), this.a);
        float M2 = pl.M(13.0f);
        Paint paint = this.b;
        float strokeWidth = M2 - (paint.getStrokeWidth() / 2.0f);
        float max = Math.max(M + strokeWidth, (((getWidth() - (2.0f * M)) * this.c) + M) - strokeWidth);
        canvas.drawCircle(max, height, M2, paint);
        e08.H1(max, height, strokeWidth, mo2.o(ko2Var.l1, (int) (this.c * 255.0f)), canvas);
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
