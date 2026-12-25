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
public final class br2 extends View {
    public final Paint a;
    public final Paint b;
    public float c;
    public final kr2 d;

    public br2(kr2 kr2Var, Context context) {
        super(context);
        this.d = kr2Var;
        this.a = new Paint(1);
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(cn.M(3.0f));
    }

    public final void a() {
        this.a.setShader(new LinearGradient(0.0f, 0.0f, getWidth(), 0.0f, new int[]{0, this.d.o1}, (float[]) null, Shader.TileMode.CLAMP));
    }

    public final void b(float f) {
        float M = cn.M(6.0f);
        float a = igf.a(((f - M) + (cn.M(13.0f) - (this.b.getStrokeWidth() / 2.0f))) / (getWidth() - (M * 2.0f)), 0.0f, 1.0f);
        this.c = a;
        kr2 kr2Var = this.d;
        kr2Var.A0(mr2.p(kr2Var.o1, (int) (a * 255.0f)), 1);
        invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Path path;
        Path path2;
        Path path3;
        super.onDraw(canvas);
        float height = getHeight() / 2.0f;
        float M = cn.M(6.0f);
        RectF rectF = cn.P;
        float f = height - M;
        float f2 = height + M;
        rectF.set(M, f, getWidth() - M, f2);
        canvas.save();
        kr2 kr2Var = this.d;
        path = kr2Var.n1;
        path.rewind();
        path2 = kr2Var.n1;
        path2.addRoundRect(rectF, cn.M(16.0f), cn.M(16.0f), Path.Direction.CW);
        path3 = kr2Var.n1;
        canvas.clipPath(path3);
        ya8.I1(canvas, rectF, cn.M(6.0f));
        canvas.restore();
        rectF.set(M, f, getWidth() - M, f2);
        canvas.drawRoundRect(rectF, cn.M(16.0f), cn.M(16.0f), this.a);
        float M2 = cn.M(13.0f);
        Paint paint = this.b;
        float strokeWidth = M2 - (paint.getStrokeWidth() / 2.0f);
        float max = Math.max(M + strokeWidth, (((getWidth() - (2.0f * M)) * this.c) + M) - strokeWidth);
        canvas.drawCircle(max, height, M2, paint);
        ya8.J1(max, height, strokeWidth, mr2.p(kr2Var.o1, (int) (this.c * 255.0f)), canvas);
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
