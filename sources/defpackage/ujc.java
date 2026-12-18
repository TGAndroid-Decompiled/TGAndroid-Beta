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
public final class ujc extends qsc {
    public final re3 r3;
    public final hn s3;
    public Drawable t3;
    public int u3;
    public final Paint v3;

    public ujc(Activity activity, int i, rjc rjcVar, ljc ljcVar, ljc ljcVar2, f6c f6cVar) {
        super(activity, i, 0, false, rjcVar, ljcVar, ljcVar2, f6cVar);
        this.r3 = new re3((byte) 12);
        this.s3 = new hn(320L, this, i83.h);
        this.v3 = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        float d = this.s3.d(canScrollVertically(-1));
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
            if (childAt instanceof dkc) {
                dkc dkcVar = (dkc) childAt;
                if (dkcVar.I) {
                    if (height > dkcVar.getY()) {
                        height = dkcVar.getY();
                        RecyclerView.U(dkcVar);
                    }
                    if (f < dkcVar.getY() + dkcVar.getHeight()) {
                        f = dkcVar.getY() + dkcVar.getHeight();
                        RecyclerView.U(dkcVar);
                    }
                }
            }
        }
        if (f > height) {
            int i3 = j6c.m9;
            f6c f6cVar = this.r2;
            int u0 = j6c.u0(i3, f6cVar);
            Paint paint = this.v3;
            paint.setColor(u0);
            RectF rectF = cm.P;
            rectF.set((getWidth() - cm.M(56.0f)) / 2.0f, height, (cm.M(56.0f) + getWidth()) / 2.0f, f);
            canvas2.drawRoundRect(rectF, cm.M(6.0f), cm.M(6.0f), paint);
            if (this.t3 == null) {
                this.t3 = getContext().getResources().getDrawable(2131232215).mutate();
            }
            int u02 = j6c.u0(j6c.V8, f6cVar);
            if (this.u3 != u02) {
                Drawable drawable = this.t3;
                this.u3 = u02;
                drawable.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
            }
            this.t3.setBounds((int) (rectF.left + cm.M(4.0f)), (int) (rectF.top + cm.M(2.66f)), (int) (rectF.left + cm.M(13.66f)), (int) (rectF.top + cm.M(12.32f)));
            this.t3.draw(canvas2);
        }
        super.dispatchDraw(canvas2);
        if (i > 0) {
            canvas2.save();
            RectF rectF2 = cm.P;
            rectF2.set(0.0f, 0.0f, getWidth(), cm.M(12.0f));
            this.r3.n(canvas2, rectF2, 1, d);
            canvas2.restore();
            canvas2.restore();
        }
    }
}
