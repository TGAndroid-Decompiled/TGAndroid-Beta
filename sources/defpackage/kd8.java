package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
public final class kd8 extends tb9 {
    public final Paint f3;
    public final Paint g3;
    public boolean h3;
    public boolean i3;
    public final lm j3;
    public final lm k3;

    public kd8(Context context) {
        super(context, null);
        Paint paint = new Paint(1);
        this.f3 = paint;
        Paint paint2 = new Paint(1);
        this.g3 = paint2;
        this.j3 = new lm(this);
        this.k3 = new lm(this);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, gl.M(8.0f), new int[]{-16777216, 0}, new float[]{0.0f, 1.0f}, tileMode));
        paint2.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, gl.M(8.0f), new int[]{0, -16777216}, new float[]{0.0f, 1.0f}, tileMode));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        super.dispatchDraw(canvas);
        float f2 = 1.0f;
        if (this.h3) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        Paint paint = this.f3;
        paint.setAlpha((int) (this.j3.e(false, f) * 255.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), gl.M(8.0f), paint);
        if (!this.i3) {
            f2 = 0.0f;
        }
        Paint paint2 = this.g3;
        paint2.setAlpha((int) (this.k3.e(false, f2) * 255.0f));
        canvas.save();
        canvas.translate(0.0f, getHeight() - gl.M(8.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), gl.M(8.0f), paint2);
        canvas.restore();
    }

    @Override
    public final void o0(int i) {
        boolean canScrollVertically = canScrollVertically(-1);
        boolean canScrollVertically2 = canScrollVertically(1);
        if (canScrollVertically == this.h3 && canScrollVertically2 == this.i3) {
            return;
        }
        this.h3 = canScrollVertically;
        this.i3 = canScrollVertically2;
        invalidate();
    }
}
