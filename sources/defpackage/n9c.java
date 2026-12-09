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
public final class n9c extends gic {
    public final xo3 o3;
    public final gn p3;
    public Drawable q3;
    public int r3;
    public final Paint s3;

    public n9c(Activity activity, int i, k9c k9cVar, f9c f9cVar, f9c f9cVar2, iwb iwbVar) {
        super(activity, i, 0, false, k9cVar, f9cVar, f9cVar2, iwbVar);
        this.o3 = new xo3((byte) 8);
        this.p3 = new gn(320L, this, t63.h);
        this.s3 = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        float d = this.p3.d(canScrollVertically(-1));
        int i = (d > 0.0f ? 1 : (d == 0.0f ? 0 : -1));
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
            if (childAt instanceof w9c) {
                w9c w9cVar = (w9c) childAt;
                if (w9cVar.F) {
                    if (height > w9cVar.getY()) {
                        height = w9cVar.getY();
                        RecyclerView.S(w9cVar);
                    }
                    if (f < w9cVar.getY() + w9cVar.getHeight()) {
                        f = w9cVar.getY() + w9cVar.getHeight();
                        RecyclerView.S(w9cVar);
                    }
                }
            }
        }
        if (f > height) {
            int i3 = nwb.s9;
            iwb iwbVar = this.o2;
            int w0 = nwb.w0(i3, iwbVar);
            Paint paint = this.s3;
            paint.setColor(w0);
            RectF rectF = bm.P;
            rectF.set((getWidth() - bm.M(56.0f)) / 2.0f, height, (bm.M(56.0f) + getWidth()) / 2.0f, f);
            canvas2.drawRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), paint);
            if (this.q3 == null) {
                this.q3 = getContext().getResources().getDrawable(2131232211).mutate();
            }
            int w02 = nwb.w0(nwb.b9, iwbVar);
            if (this.r3 != w02) {
                Drawable drawable = this.q3;
                this.r3 = w02;
                drawable.setColorFilter(new PorterDuffColorFilter(w02, PorterDuff.Mode.SRC_IN));
            }
            this.q3.setBounds((int) (rectF.left + bm.M(4.0f)), (int) (rectF.top + bm.M(2.66f)), (int) (rectF.left + bm.M(13.66f)), (int) (rectF.top + bm.M(12.32f)));
            this.q3.draw(canvas2);
        }
        super.dispatchDraw(canvas2);
        if (i > 0) {
            canvas2.save();
            RectF rectF2 = bm.P;
            rectF2.set(0.0f, 0.0f, getWidth(), bm.M(12.0f));
            this.o3.r(canvas2, rectF2, 1, d);
            canvas2.restore();
            canvas2.restore();
        }
    }
}
