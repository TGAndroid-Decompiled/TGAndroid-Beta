package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class ih4 extends FrameLayout implements kvb {
    public final Paint a;
    public final float[] b;
    private Path c;
    public float d;

    public ih4(Activity activity) {
        super(activity);
        Paint paint = new Paint();
        this.a = paint;
        this.b = new float[8];
        this.c = new Path();
        setWillNotDraw(false);
        paint.setColor(svb.x0(null, svb.Di, false));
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
        RectF rectF = ul.P;
        rectF.set(0.0f, 0.0f, measuredWidth - ul.W1(this.d, 0, ul.M(4.0f)), getMeasuredHeight());
        a(ul.M(8.0f), ul.W1(this.d, 0, ul.M(8.0f)));
        Path path = this.c;
        Path.Direction direction = Path.Direction.CW;
        float[] fArr = this.b;
        path.addRoundRect(rectF, fArr, direction);
        Path path2 = this.c;
        Paint paint = this.a;
        canvas.drawPath(path2, paint);
        this.c.rewind();
        rectF.set(measuredWidth + ul.W1(this.d, 0, ul.M(4.0f)), 0.0f, getMeasuredWidth(), getMeasuredHeight());
        a(ul.W1(this.d, 0, ul.M(8.0f)), ul.M(8.0f));
        this.c.addRoundRect(rectF, fArr, direction);
        canvas.drawPath(this.c, paint);
    }

    @Override
    public final void updateColors() {
        try {
            this.a.setColor(svb.x0(null, svb.Di, false));
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
