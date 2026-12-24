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
public final class aec extends pmc {
    public final ue3 n3;
    public final gn o3;
    public Drawable p3;
    public int q3;
    public final Paint r3;

    public aec(Activity activity, int i, xdc xdcVar, rdc rdcVar, rdc rdcVar2, k0c k0cVar) {
        super(activity, i, 0, false, xdcVar, rdcVar, rdcVar2, k0cVar);
        this.n3 = new ue3((byte) 9);
        this.o3 = new gn(320L, this, a73.h);
        this.r3 = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        float e = this.o3.e(canScrollVertically(-1));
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
            if (childAt instanceof jec) {
                jec jecVar = (jec) childAt;
                if (jecVar.F) {
                    if (height > jecVar.getY()) {
                        height = jecVar.getY();
                        RecyclerView.U(jecVar);
                    }
                    if (f < jecVar.getY() + jecVar.getHeight()) {
                        f = jecVar.getY() + jecVar.getHeight();
                        RecyclerView.U(jecVar);
                    }
                }
            }
        }
        if (f > height) {
            int i3 = p0c.m9;
            k0c k0cVar = this.o2;
            int u0 = p0c.u0(i3, k0cVar);
            Paint paint = this.r3;
            paint.setColor(u0);
            RectF rectF = bm.P;
            rectF.set((getWidth() - bm.M(56.0f)) / 2.0f, height, (bm.M(56.0f) + getWidth()) / 2.0f, f);
            canvas2.drawRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), paint);
            if (this.p3 == null) {
                this.p3 = getContext().getResources().getDrawable(2131232215).mutate();
            }
            int u02 = p0c.u0(p0c.V8, k0cVar);
            if (this.q3 != u02) {
                Drawable drawable = this.p3;
                this.q3 = u02;
                drawable.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
            }
            this.p3.setBounds((int) (rectF.left + bm.M(4.0f)), (int) (rectF.top + bm.M(2.66f)), (int) (rectF.left + bm.M(13.66f)), (int) (rectF.top + bm.M(12.32f)));
            this.p3.draw(canvas2);
        }
        super.dispatchDraw(canvas2);
        if (i > 0) {
            canvas2.save();
            RectF rectF2 = bm.P;
            rectF2.set(0.0f, 0.0f, getWidth(), bm.M(12.0f));
            this.n3.q(canvas2, rectF2, 1, e);
            canvas2.restore();
            canvas2.restore();
        }
    }
}
