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
public final class okc extends ptc {
    public final z63 q3;
    public final io r3;
    public Drawable s3;
    public int t3;
    public final Paint u3;

    public okc(Activity activity, int i, lkc lkcVar, fkc fkcVar, fkc fkcVar2, z6c z6cVar) {
        super(activity, i, 0, false, lkcVar, fkcVar, fkcVar2, z6cVar);
        this.q3 = new z63((byte) 13);
        this.r3 = new io(320L, this, k93.h);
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
            if (childAt instanceof xkc) {
                xkc xkcVar = (xkc) childAt;
                if (xkcVar.I) {
                    if (height > xkcVar.getY()) {
                        height = xkcVar.getY();
                        RecyclerView.U(xkcVar);
                    }
                    if (f < xkcVar.getY() + xkcVar.getHeight()) {
                        f = xkcVar.getY() + xkcVar.getHeight();
                        RecyclerView.U(xkcVar);
                    }
                }
            }
        }
        if (f > height) {
            int i3 = d7c.m9;
            z6c z6cVar = this.r2;
            int u0 = d7c.u0(i3, z6cVar);
            Paint paint = this.u3;
            paint.setColor(u0);
            RectF rectF = cn.P;
            rectF.set((getWidth() - cn.M(56.0f)) / 2.0f, height, (cn.M(56.0f) + getWidth()) / 2.0f, f);
            canvas2.drawRoundRect(rectF, cn.M(6.0f), cn.M(6.0f), paint);
            if (this.s3 == null) {
                this.s3 = getContext().getResources().getDrawable(2131232216).mutate();
            }
            int u02 = d7c.u0(d7c.V8, z6cVar);
            if (this.t3 != u02) {
                Drawable drawable = this.s3;
                this.t3 = u02;
                drawable.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
            }
            this.s3.setBounds((int) (rectF.left + cn.M(4.0f)), (int) (rectF.top + cn.M(2.66f)), (int) (rectF.left + cn.M(13.66f)), (int) (rectF.top + cn.M(12.32f)));
            this.s3.draw(canvas2);
        }
        super.dispatchDraw(canvas2);
        if (i > 0) {
            canvas2.save();
            RectF rectF2 = cn.P;
            rectF2.set(0.0f, 0.0f, getWidth(), cn.M(12.0f));
            this.q3.l(canvas2, rectF2, 1, e);
            canvas2.restore();
            canvas2.restore();
        }
    }
}
