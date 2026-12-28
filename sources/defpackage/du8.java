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
public final class du8 extends kf9 {
    public final Paint i3;
    private Path j3;
    public final fu8 k3;

    public du8(fu8 fu8Var, Context context) {
        super(context, null);
        this.k3 = fu8Var;
        Paint paint = new Paint(1);
        this.i3 = paint;
        paint.setColor(aje.v0(null, aje.b5, false));
        this.j3 = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        this.j3.rewind();
        RectF rectF = nm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.j3.addRoundRect(rectF, nm.M(16.0f), nm.M(16.0f), Path.Direction.CW);
        int v0 = aje.v0(null, aje.b5, false);
        Paint paint = this.i3;
        paint.setColor(v0);
        canvas.drawPath(this.j3, paint);
        canvas.save();
        canvas.clipPath(this.j3);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.k3.n.u0 >= 1.0f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.k3.n.u0 >= 1.0f) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        PremiumPreviewFragment premiumPreviewFragment = this.k3.n;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            ArrayList arrayList = premiumPreviewFragment.d;
            if (i5 < arrayList.size()) {
                premiumPreviewFragment.Q.a((hu8) arrayList.get(i5), false);
                premiumPreviewFragment.Q.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
                ((hu8) arrayList.get(i5)).h = i6;
                i6 += premiumPreviewFragment.Q.getMeasuredHeight();
                i5++;
            } else {
                premiumPreviewFragment.S = i6;
                return;
            }
        }
    }
}
