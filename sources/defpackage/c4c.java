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
public final class c4c extends scc {
    public final wn3 n3;
    public final mn o3;
    public Drawable p3;
    public int q3;
    public final Paint r3;

    public c4c(Activity activity, int i, z3c z3cVar, u3c u3cVar, u3c u3cVar2, wqb wqbVar) {
        super(activity, i, 0, false, z3cVar, u3cVar, u3cVar2, wqbVar);
        this.n3 = new wn3((byte) 8);
        this.o3 = new mn(320L, this, r53.h);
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
            if (childAt instanceof l4c) {
                l4c l4cVar = (l4c) childAt;
                if (l4cVar.F) {
                    if (height > l4cVar.getY()) {
                        height = l4cVar.getY();
                        RecyclerView.S(l4cVar);
                    }
                    if (f < l4cVar.getY() + l4cVar.getHeight()) {
                        f = l4cVar.getY() + l4cVar.getHeight();
                        RecyclerView.S(l4cVar);
                    }
                }
            }
        }
        if (f > height) {
            int i3 = brb.s9;
            wqb wqbVar = this.o2;
            int v0 = brb.v0(i3, wqbVar);
            Paint paint = this.r3;
            paint.setColor(v0);
            RectF rectF = hm.P;
            rectF.set((getWidth() - hm.L(56.0f)) / 2.0f, height, (hm.L(56.0f) + getWidth()) / 2.0f, f);
            canvas2.drawRoundRect(rectF, hm.L(6.0f), hm.L(6.0f), paint);
            if (this.p3 == null) {
                this.p3 = getContext().getResources().getDrawable(2131232207).mutate();
            }
            int v02 = brb.v0(brb.b9, wqbVar);
            if (this.q3 != v02) {
                Drawable drawable = this.p3;
                this.q3 = v02;
                drawable.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN));
            }
            this.p3.setBounds((int) (rectF.left + hm.L(4.0f)), (int) (rectF.top + hm.L(2.66f)), (int) (rectF.left + hm.L(13.66f)), (int) (rectF.top + hm.L(12.32f)));
            this.p3.draw(canvas2);
        }
        super.dispatchDraw(canvas2);
        if (i > 0) {
            canvas2.save();
            RectF rectF2 = hm.P;
            rectF2.set(0.0f, 0.0f, getWidth(), hm.L(12.0f));
            this.n3.r(canvas2, rectF2, 1, d);
            canvas2.restore();
            canvas2.restore();
        }
    }
}
