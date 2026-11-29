package defpackage;

import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;
public final class ga3 extends View implements tqb {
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(13.0f), 1073741824));
        setTop(this.c);
    }

    public void setTop(boolean z) {
        this.a.rewind();
        this.c = z;
        if (z) {
            float L = hm.L(14.0f);
            RectF rectF = hm.P;
            rectF.set(0.0f, hm.L(4.0f), getMeasuredWidth(), hm.L(4.0f) + (getMeasuredHeight() << 1));
            this.a.addRoundRect(rectF, L, L, Path.Direction.CW);
            return;
        }
        float L2 = hm.L(8.0f);
        RectF rectF2 = hm.P;
        rectF2.set(0.0f, ((-getMeasuredHeight()) << 1) - hm.L(4.0f), getMeasuredWidth(), getMeasuredHeight() - hm.L(4.0f));
        this.a.addRoundRect(rectF2, L2, L2, Path.Direction.CW);
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setColor(brb.w0(null, brb.d6, false));
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
