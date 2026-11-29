package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class ef4 extends FrameLayout implements tqb {
    public final Paint a;
    public final float[] b;
    private Path c;
    public float d;

    public ef4(Activity activity) {
        super(activity);
        Paint paint = new Paint();
        this.a = paint;
        this.b = new float[8];
        this.c = new Path();
        setWillNotDraw(false);
        paint.setColor(brb.w0(null, brb.Fi, false));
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
        RectF rectF = hm.P;
        rectF.set(0.0f, 0.0f, measuredWidth - hm.U1(this.d, 0, hm.L(4.0f)), getMeasuredHeight());
        a(hm.L(8.0f), hm.U1(this.d, 0, hm.L(8.0f)));
        Path path = this.c;
        Path.Direction direction = Path.Direction.CW;
        float[] fArr = this.b;
        path.addRoundRect(rectF, fArr, direction);
        Path path2 = this.c;
        Paint paint = this.a;
        canvas.drawPath(path2, paint);
        this.c.rewind();
        rectF.set(measuredWidth + hm.U1(this.d, 0, hm.L(4.0f)), 0.0f, getMeasuredWidth(), getMeasuredHeight());
        a(hm.U1(this.d, 0, hm.L(8.0f)), hm.L(8.0f));
        this.c.addRoundRect(rectF, fArr, direction);
        canvas.drawPath(this.c, paint);
    }

    @Override
    public final void updateColors() {
        try {
            this.a.setColor(brb.w0(null, brb.Fi, false));
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
