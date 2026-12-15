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
public final class mu8 extends gg9 {
    public final Paint g3;
    private Path h3;
    public final pu8 i3;

    public mu8(pu8 pu8Var, Context context) {
        super(context, null);
        this.i3 = pu8Var;
        Paint paint = new Paint(1);
        this.g3 = paint;
        paint.setColor(gyb.v0(null, gyb.b5, false));
        this.h3 = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        this.h3.rewind();
        RectF rectF = bm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.h3.addRoundRect(rectF, bm.M(16.0f), bm.M(16.0f), Path.Direction.CW);
        int v0 = gyb.v0(null, gyb.b5, false);
        Paint paint = this.g3;
        paint.setColor(v0);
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
                premiumPreviewFragment.N.a((ru8) arrayList.get(i5), false);
                premiumPreviewFragment.N.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
                ((ru8) arrayList.get(i5)).h = i6;
                i6 += premiumPreviewFragment.N.getMeasuredHeight();
                i5++;
            } else {
                premiumPreviewFragment.P = i6;
                return;
            }
        }
    }
}
