package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class df4 extends FrameLayout implements qrb {
    public final Paint a;
    public final float[] b;
    private Path c;
    public float d;

    public df4(Activity activity) {
        super(activity);
        Paint paint = new Paint();
        this.a = paint;
        this.b = new float[8];
        this.c = new Path();
        setWillNotDraw(false);
        paint.setColor(xrb.w0(null, xrb.Fi, false));
    }

    public final void a(float f, float f2) {
        float[] fArr = this.b;
        fArr[7] = f;
        fArr[6] = f;
        fArr[1] = f;
        fArr[0] = f;
        fArr[5] = f2;
        fArr[4] = f2;
        fArr[3] = f2;
        fArr[2] = f2;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float measuredWidth = getMeasuredWidth() / 2.0f;
        this.c.rewind();
        RectF rectF = hl.P;
        rectF.set(0.0f, 0.0f, measuredWidth - hl.V1(this.d, 0, hl.M(4.0f)), getMeasuredHeight());
        a(hl.M(8.0f), hl.V1(this.d, 0, hl.M(8.0f)));
        Path path = this.c;
        Path.Direction direction = Path.Direction.CW;
        float[] fArr = this.b;
        path.addRoundRect(rectF, fArr, direction);
        Path path2 = this.c;
        Paint paint = this.a;
        canvas.drawPath(path2, paint);
        this.c.rewind();
        rectF.set(measuredWidth + hl.V1(this.d, 0, hl.M(4.0f)), 0.0f, getMeasuredWidth(), getMeasuredHeight());
        a(hl.V1(this.d, 0, hl.M(8.0f)), hl.M(8.0f));
        this.c.addRoundRect(rectF, fArr, direction);
        canvas.drawPath(this.c, paint);
    }

    @Override
    public final void updateColors() {
        try {
            this.a.setColor(xrb.w0(null, xrb.Fi, false));
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
