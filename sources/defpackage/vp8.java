package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
public final class vp8 extends uo9 {
    public final Paint i3;
    public final Paint j3;
    public boolean k3;
    public boolean l3;
    public final io m3;
    public final io n3;

    public vp8(Context context) {
        super(context, null);
        Paint paint = new Paint(1);
        this.i3 = paint;
        Paint paint2 = new Paint(1);
        this.j3 = paint2;
        this.m3 = new io(this);
        this.n3 = new io(this);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, cn.M(8.0f), new int[]{-16777216, 0}, new float[]{0.0f, 1.0f}, tileMode));
        paint2.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, cn.M(8.0f), new int[]{0, -16777216}, new float[]{0.0f, 1.0f}, tileMode));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        super.dispatchDraw(canvas);
        float f2 = 1.0f;
        if (this.k3) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        Paint paint = this.i3;
        paint.setAlpha((int) (this.m3.f(false, f) * 255.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), cn.M(8.0f), paint);
        if (!this.l3) {
            f2 = 0.0f;
        }
        Paint paint2 = this.j3;
        paint2.setAlpha((int) (this.n3.f(false, f2) * 255.0f));
        canvas.save();
        canvas.translate(0.0f, getHeight() - cn.M(8.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), cn.M(8.0f), paint2);
        canvas.restore();
    }

    @Override
    public final void q0(int i) {
        boolean canScrollVertically = canScrollVertically(-1);
        boolean canScrollVertically2 = canScrollVertically(1);
        if (canScrollVertically == this.k3 && canScrollVertically2 == this.l3) {
            return;
        }
        this.k3 = canScrollVertically;
        this.l3 = canScrollVertically2;
        invalidate();
    }
}
