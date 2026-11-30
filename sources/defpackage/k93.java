package defpackage;

import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;
public final class k93 extends View implements qrb {
    Path a;
    public Paint b;
    public boolean c;

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        requestLayout();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(this.a, this.b);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hl.M(13.0f), 1073741824));
        setTop(this.c);
    }

    public void setTop(boolean z) {
        this.a.rewind();
        this.c = z;
        if (z) {
            float M = hl.M(14.0f);
            RectF rectF = hl.P;
            rectF.set(0.0f, hl.M(4.0f), getMeasuredWidth(), hl.M(4.0f) + (getMeasuredHeight() << 1));
            this.a.addRoundRect(rectF, M, M, Path.Direction.CW);
            return;
        }
        float M2 = hl.M(8.0f);
        RectF rectF2 = hl.P;
        rectF2.set(0.0f, ((-getMeasuredHeight()) << 1) - hl.M(4.0f), getMeasuredWidth(), getMeasuredHeight() - hl.M(4.0f));
        this.a.addRoundRect(rectF2, M2, M2, Path.Direction.CW);
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setColor(xrb.w0(null, xrb.d6, false));
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
