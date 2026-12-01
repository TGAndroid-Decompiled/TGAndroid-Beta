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
public final class g6c extends vec {
    public final un3 n3;
    public final lm o3;
    public Drawable p3;
    public int q3;
    public final Paint r3;

    public g6c(Activity activity, int i, d6c d6cVar, y5c y5cVar, y5c y5cVar2, atb atbVar) {
        super(activity, i, 0, false, d6cVar, y5cVar, y5cVar2, atbVar);
        this.n3 = new un3((byte) 8);
        this.o3 = new lm(320L, this, q53.h);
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
            if (childAt instanceof p6c) {
                p6c p6cVar = (p6c) childAt;
                if (p6cVar.F) {
                    if (height > p6cVar.getY()) {
                        height = p6cVar.getY();
                        RecyclerView.S(p6cVar);
                    }
                    if (f < p6cVar.getY() + p6cVar.getHeight()) {
                        f = p6cVar.getY() + p6cVar.getHeight();
                        RecyclerView.S(p6cVar);
                    }
                }
            }
        }
        if (f > height) {
            int i3 = etb.s9;
            atb atbVar = this.o2;
            int v0 = etb.v0(i3, atbVar);
            Paint paint = this.r3;
            paint.setColor(v0);
            RectF rectF = gl.P;
            rectF.set((getWidth() - gl.M(56.0f)) / 2.0f, height, (gl.M(56.0f) + getWidth()) / 2.0f, f);
            canvas2.drawRoundRect(rectF, gl.M(6.0f), gl.M(6.0f), paint);
            if (this.p3 == null) {
                this.p3 = getContext().getResources().getDrawable(2131232209).mutate();
            }
            int v02 = etb.v0(etb.b9, atbVar);
            if (this.q3 != v02) {
                Drawable drawable = this.p3;
                this.q3 = v02;
                drawable.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN));
            }
            this.p3.setBounds((int) (rectF.left + gl.M(4.0f)), (int) (rectF.top + gl.M(2.66f)), (int) (rectF.left + gl.M(13.66f)), (int) (rectF.top + gl.M(12.32f)));
            this.p3.draw(canvas2);
        }
        super.dispatchDraw(canvas2);
        if (i > 0) {
            canvas2.save();
            RectF rectF2 = gl.P;
            rectF2.set(0.0f, 0.0f, getWidth(), gl.M(12.0f));
            this.n3.s(canvas2, rectF2, 1, d);
            canvas2.restore();
            canvas2.restore();
        }
    }
}
