package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
public final class vg8 extends hf9 {
    public final Paint g3;
    public final Paint h3;
    public boolean i3;
    public boolean j3;
    public final gn k3;
    public final gn l3;

    public vg8(Context context) {
        super(context, null);
        Paint paint = new Paint(1);
        this.g3 = paint;
        Paint paint2 = new Paint(1);
        this.h3 = paint2;
        this.k3 = new gn(this);
        this.l3 = new gn(this);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(8.0f), new int[]{-16777216, 0}, new float[]{0.0f, 1.0f}, tileMode));
        paint2.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(8.0f), new int[]{0, -16777216}, new float[]{0.0f, 1.0f}, tileMode));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        super.dispatchDraw(canvas);
        float f2 = 1.0f;
        if (this.i3) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        Paint paint = this.g3;
        paint.setAlpha((int) (this.k3.e(false, f) * 255.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), bm.M(8.0f), paint);
        if (!this.j3) {
            f2 = 0.0f;
        }
        Paint paint2 = this.h3;
        paint2.setAlpha((int) (this.l3.e(false, f2) * 255.0f));
        canvas.save();
        canvas.translate(0.0f, getHeight() - bm.M(8.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), bm.M(8.0f), paint2);
        canvas.restore();
    }

    @Override
    public final void o0(int i) {
        boolean canScrollVertically = canScrollVertically(-1);
        boolean canScrollVertically2 = canScrollVertically(1);
        if (canScrollVertically == this.i3 && canScrollVertically2 == this.j3) {
            return;
        }
        this.i3 = canScrollVertically;
        this.j3 = canScrollVertically2;
        invalidate();
    }
}
