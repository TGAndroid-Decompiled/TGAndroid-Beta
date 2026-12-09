package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class mh4 extends FrameLayout implements fwb {
    public final Paint a;
    public final float[] b;
    private Path c;
    public float d;

    public mh4(Activity activity) {
        super(activity);
        Paint paint = new Paint();
        this.a = paint;
        this.b = new float[8];
        this.c = new Path();
        setWillNotDraw(false);
        paint.setColor(nwb.x0(null, nwb.Di, false));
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
        RectF rectF = bm.P;
        rectF.set(0.0f, 0.0f, measuredWidth - bm.X1(this.d, 0, bm.M(4.0f)), getMeasuredHeight());
        a(bm.M(8.0f), bm.X1(this.d, 0, bm.M(8.0f)));
        Path path = this.c;
        Path.Direction direction = Path.Direction.CW;
        float[] fArr = this.b;
        path.addRoundRect(rectF, fArr, direction);
        Path path2 = this.c;
        Paint paint = this.a;
        canvas.drawPath(path2, paint);
        this.c.rewind();
        rectF.set(measuredWidth + bm.X1(this.d, 0, bm.M(4.0f)), 0.0f, getMeasuredWidth(), getMeasuredHeight());
        a(bm.X1(this.d, 0, bm.M(8.0f)), bm.M(8.0f));
        this.c.addRoundRect(rectF, fArr, direction);
        canvas.drawPath(this.c, paint);
    }

    @Override
    public final void updateColors() {
        try {
            this.a.setColor(nwb.x0(null, nwb.Di, false));
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
