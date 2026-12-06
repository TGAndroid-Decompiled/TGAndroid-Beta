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
public final class t8c extends mhc {
    public final uo3 o3;
    public final zm p3;
    public Drawable q3;
    public int r3;
    public final Paint s3;

    public t8c(Activity activity, int i, q8c q8cVar, l8c l8cVar, l8c l8cVar2, nvb nvbVar) {
        super(activity, i, 0, false, q8cVar, l8cVar, l8cVar2, nvbVar);
        this.o3 = new uo3((byte) 8);
        this.p3 = new zm(320L, this, n63.h);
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
            if (childAt instanceof c9c) {
                c9c c9cVar = (c9c) childAt;
                if (c9cVar.F) {
                    if (height > c9cVar.getY()) {
                        height = c9cVar.getY();
                        RecyclerView.S(c9cVar);
                    }
                    if (f < c9cVar.getY() + c9cVar.getHeight()) {
                        f = c9cVar.getY() + c9cVar.getHeight();
                        RecyclerView.S(c9cVar);
                    }
                }
            }
        }
        if (f > height) {
            int i3 = svb.s9;
            nvb nvbVar = this.o2;
            int w0 = svb.w0(i3, nvbVar);
            Paint paint = this.s3;
            paint.setColor(w0);
            RectF rectF = ul.P;
            rectF.set((getWidth() - ul.M(56.0f)) / 2.0f, height, (ul.M(56.0f) + getWidth()) / 2.0f, f);
            canvas2.drawRoundRect(rectF, ul.M(6.0f), ul.M(6.0f), paint);
            if (this.q3 == null) {
                this.q3 = getContext().getResources().getDrawable(2131232209).mutate();
            }
            int w02 = svb.w0(svb.b9, nvbVar);
            if (this.r3 != w02) {
                Drawable drawable = this.q3;
                this.r3 = w02;
                drawable.setColorFilter(new PorterDuffColorFilter(w02, PorterDuff.Mode.SRC_IN));
            }
            this.q3.setBounds((int) (rectF.left + ul.M(4.0f)), (int) (rectF.top + ul.M(2.66f)), (int) (rectF.left + ul.M(13.66f)), (int) (rectF.top + ul.M(12.32f)));
            this.q3.draw(canvas2);
        }
        super.dispatchDraw(canvas2);
        if (i > 0) {
            canvas2.save();
            RectF rectF2 = ul.P;
            rectF2.set(0.0f, 0.0f, getWidth(), ul.M(12.0f));
            this.o3.r(canvas2, rectF2, 1, d);
            canvas2.restore();
            canvas2.restore();
        }
    }
}
