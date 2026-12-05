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
public final class n8c extends fhc {
    public final oo3 n3;
    public final um o3;
    public Drawable p3;
    public int q3;
    public final Paint r3;

    public n8c(Activity activity, int i, k8c k8cVar, f8c f8cVar, f8c f8cVar2, hvb hvbVar) {
        super(activity, i, 0, false, k8cVar, f8cVar, f8cVar2, hvbVar);
        this.n3 = new oo3((byte) 8);
        this.o3 = new um(320L, this, j63.h);
        this.r3 = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        float d = this.o3.d(canScrollVertically(-1));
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
            if (childAt instanceof w8c) {
                w8c w8cVar = (w8c) childAt;
                if (w8cVar.F) {
                    if (height > w8cVar.getY()) {
                        height = w8cVar.getY();
                        RecyclerView.S(w8cVar);
                    }
                    if (f < w8cVar.getY() + w8cVar.getHeight()) {
                        f = w8cVar.getY() + w8cVar.getHeight();
                        RecyclerView.S(w8cVar);
                    }
                }
            }
        }
        if (f > height) {
            int i3 = lvb.s9;
            hvb hvbVar = this.o2;
            int v0 = lvb.v0(i3, hvbVar);
            Paint paint = this.r3;
            paint.setColor(v0);
            RectF rectF = pl.P;
            rectF.set((getWidth() - pl.M(56.0f)) / 2.0f, height, (pl.M(56.0f) + getWidth()) / 2.0f, f);
            canvas2.drawRoundRect(rectF, pl.M(6.0f), pl.M(6.0f), paint);
            if (this.p3 == null) {
                this.p3 = getContext().getResources().getDrawable(2131232209).mutate();
            }
            int v02 = lvb.v0(lvb.b9, hvbVar);
            if (this.q3 != v02) {
                Drawable drawable = this.p3;
                this.q3 = v02;
                drawable.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN));
            }
            this.p3.setBounds((int) (rectF.left + pl.M(4.0f)), (int) (rectF.top + pl.M(2.66f)), (int) (rectF.left + pl.M(13.66f)), (int) (rectF.top + pl.M(12.32f)));
            this.p3.draw(canvas2);
        }
        super.dispatchDraw(canvas2);
        if (i > 0) {
            canvas2.save();
            RectF rectF2 = pl.P;
            rectF2.set(0.0f, 0.0f, getWidth(), pl.M(12.0f));
            this.n3.r(canvas2, rectF2, 1, d);
            canvas2.restore();
            canvas2.restore();
        }
    }
}
