package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.PremiumPreviewFragment;
public final class ls8 extends ce9 {
    public final Paint g3;
    private Path h3;
    public final os8 i3;

    public ls8(os8 os8Var, Context context) {
        super(context, null);
        this.i3 = os8Var;
        Paint paint = new Paint(1);
        this.g3 = paint;
        paint.setColor(svb.x0(null, svb.h5, false));
        this.h3 = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        this.h3.rewind();
        RectF rectF = ul.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.h3.addRoundRect(rectF, ul.M(16.0f), ul.M(16.0f), Path.Direction.CW);
        int x0 = svb.x0(null, svb.h5, false);
        Paint paint = this.g3;
        paint.setColor(x0);
        canvas.drawPath(this.h3, paint);
        canvas.save();
        canvas.clipPath(this.h3);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.i3.n.r0 >= 1.0f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.i3.n.r0 >= 1.0f) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        PremiumPreviewFragment premiumPreviewFragment = this.i3.n;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            ArrayList arrayList = premiumPreviewFragment.d;
            if (i5 < arrayList.size()) {
                premiumPreviewFragment.N.a((qs8) arrayList.get(i5), false);
                premiumPreviewFragment.N.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
                ((qs8) arrayList.get(i5)).h = i6;
                i6 += premiumPreviewFragment.N.getMeasuredHeight();
                i5++;
            } else {
                premiumPreviewFragment.P = i6;
                return;
            }
        }
    }
}
