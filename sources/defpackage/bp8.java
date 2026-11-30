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
public final class bp8 extends ra9 {
    public final Paint f3;
    private Path g3;
    public final ep8 h3;

    public bp8(ep8 ep8Var, Context context) {
        super(context, null);
        this.h3 = ep8Var;
        Paint paint = new Paint(1);
        this.f3 = paint;
        paint.setColor(xrb.w0(null, xrb.h5, false));
        this.g3 = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        this.g3.rewind();
        RectF rectF = hl.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.g3.addRoundRect(rectF, hl.M(16.0f), hl.M(16.0f), Path.Direction.CW);
        int w0 = xrb.w0(null, xrb.h5, false);
        Paint paint = this.f3;
        paint.setColor(w0);
        canvas.drawPath(this.g3, paint);
        canvas.save();
        canvas.clipPath(this.g3);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.h3.n.r0 >= 1.0f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.h3.n.r0 >= 1.0f) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        PremiumPreviewFragment premiumPreviewFragment = this.h3.n;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            ArrayList arrayList = premiumPreviewFragment.d;
            if (i5 < arrayList.size()) {
                premiumPreviewFragment.N.a((gp8) arrayList.get(i5), false);
                premiumPreviewFragment.N.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
                ((gp8) arrayList.get(i5)).h = i6;
                i6 += premiumPreviewFragment.N.getMeasuredHeight();
                i5++;
            } else {
                premiumPreviewFragment.P = i6;
                return;
            }
        }
    }
}
