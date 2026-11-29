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
public final class rn2 extends View {
    public final Paint a;
    public final Paint b;
    public float c;
    public final zn2 d;

    public rn2(zn2 zn2Var, Context context) {
        super(context);
        this.d = zn2Var;
        this.a = new Paint(1);
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(hm.L(3.0f));
    }

    public final void a() {
        this.a.setShader(new LinearGradient(0.0f, 0.0f, getWidth(), 0.0f, new int[]{0, this.d.p1}, (float[]) null, Shader.TileMode.CLAMP));
    }

    public final void b(float f) {
        float L = hm.L(6.0f);
        float a = owe.a(((f - L) + (hm.L(13.0f) - (this.b.getStrokeWidth() / 2.0f))) / (getWidth() - (L * 2.0f)), 0.0f, 1.0f);
        this.c = a;
        zn2 zn2Var = this.d;
        zn2Var.F0(co2.p(zn2Var.p1, (int) (a * 255.0f)), 1);
        invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Path path;
        Path path2;
        Path path3;
        super.onDraw(canvas);
        float height = getHeight() / 2.0f;
        float L = hm.L(6.0f);
        RectF rectF = hm.P;
        float f = height - L;
        float f2 = height + L;
        rectF.set(L, f, getWidth() - L, f2);
        canvas.save();
        zn2 zn2Var = this.d;
        path = zn2Var.o1;
        path.rewind();
        path2 = zn2Var.o1;
        path2.addRoundRect(rectF, hm.L(16.0f), hm.L(16.0f), Path.Direction.CW);
        path3 = zn2Var.o1;
        canvas.clipPath(path3);
        nx7.B1(canvas, rectF, hm.L(6.0f));
        canvas.restore();
        rectF.set(L, f, getWidth() - L, f2);
        canvas.drawRoundRect(rectF, hm.L(16.0f), hm.L(16.0f), this.a);
        float L2 = hm.L(13.0f);
        Paint paint = this.b;
        float strokeWidth = L2 - (paint.getStrokeWidth() / 2.0f);
        float max = Math.max(L + strokeWidth, (((getWidth() - (2.0f * L)) * this.c) + L) - strokeWidth);
        canvas.drawCircle(max, height, L2, paint);
        nx7.C1(max, height, strokeWidth, co2.p(zn2Var.p1, (int) (this.c * 255.0f)), canvas);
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
