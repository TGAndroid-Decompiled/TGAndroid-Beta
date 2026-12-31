package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class q7f extends pgf {
    public final oh2 q3;
    public final un r3;
    public Drawable s3;
    public int t3;
    public final Paint u3;

    public q7f(Activity activity, int i, n7f n7fVar, h7f h7fVar, h7f h7fVar2, wue wueVar) {
        super(activity, i, 0, false, n7fVar, h7fVar, h7fVar2, wueVar);
        this.q3 = new oh2((byte) 20);
        this.r3 = new un(320L, this, t43.h);
        this.u3 = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        float e = this.r3.e(canScrollVertically(-1));
        int i = (e > 0.0f ? 1 : (e == 0.0f ? 0 : -1));
        if (i > 0) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
        } else {
            canvas2 = canvas;
        }
        float height = getHeight();
        float f = 0.0f;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt instanceof y7f) {
                y7f y7fVar = (y7f) childAt;
                if (y7fVar.I) {
                    if (height > y7fVar.getY()) {
                        height = y7fVar.getY();
                        RecyclerView.U(y7fVar);
                    }
                    if (f < y7fVar.getY() + y7fVar.getHeight()) {
                        f = y7fVar.getY() + y7fVar.getHeight();
                        RecyclerView.U(y7fVar);
                    }
                }
            }
        }
        if (f > height) {
            int i3 = ave.m9;
            wue wueVar = this.r2;
            int u0 = ave.u0(i3, wueVar);
            Paint paint = this.u3;
            paint.setColor(u0);
            RectF rectF = pm.P;
            rectF.set((getWidth() - pm.M(56.0f)) / 2.0f, height, (pm.M(56.0f) + getWidth()) / 2.0f, f);
            canvas2.drawRoundRect(rectF, pm.M(6.0f), pm.M(6.0f), paint);
            if (this.s3 == null) {
                this.s3 = getContext().getResources().getDrawable(2131232216).mutate();
            }
            int u02 = ave.u0(ave.V8, wueVar);
            if (this.t3 != u02) {
                Drawable drawable = this.s3;
                this.t3 = u02;
                drawable.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
            }
            this.s3.setBounds((int) (rectF.left + pm.M(4.0f)), (int) (rectF.top + pm.M(2.66f)), (int) (rectF.left + pm.M(13.66f)), (int) (rectF.top + pm.M(12.32f)));
            this.s3.draw(canvas2);
        }
        super.dispatchDraw(canvas2);
        if (i > 0) {
            canvas2.save();
            RectF rectF2 = pm.P;
            rectF2.set(0.0f, 0.0f, getWidth(), pm.M(12.0f));
            this.q3.l(canvas2, rectF2, 1, e);
            canvas2.restore();
            canvas2.restore();
        }
    }
}
