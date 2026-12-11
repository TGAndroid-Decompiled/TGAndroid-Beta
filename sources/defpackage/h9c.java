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
public final class h9c extends whc {
    public final wo3 o3;
    public final fn p3;
    public Drawable q3;
    public int r3;
    public final Paint s3;

    public h9c(Activity activity, int i, e9c e9cVar, y8c y8cVar, y8c y8cVar2, ewb ewbVar) {
        super(activity, i, 0, false, e9cVar, y8cVar, y8cVar2, ewbVar);
        this.o3 = new wo3((byte) 8);
        this.p3 = new fn(320L, this, r63.h);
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
            if (childAt instanceof q9c) {
                q9c q9cVar = (q9c) childAt;
                if (q9cVar.F) {
                    if (height > q9cVar.getY()) {
                        height = q9cVar.getY();
                        RecyclerView.S(q9cVar);
                    }
                    if (f < q9cVar.getY() + q9cVar.getHeight()) {
                        f = q9cVar.getY() + q9cVar.getHeight();
                        RecyclerView.S(q9cVar);
                    }
                }
            }
        }
        if (f > height) {
            int i3 = jwb.s9;
            ewb ewbVar = this.o2;
            int w0 = jwb.w0(i3, ewbVar);
            Paint paint = this.s3;
            paint.setColor(w0);
            RectF rectF = am.P;
            rectF.set((getWidth() - am.M(56.0f)) / 2.0f, height, (am.M(56.0f) + getWidth()) / 2.0f, f);
            canvas2.drawRoundRect(rectF, am.M(6.0f), am.M(6.0f), paint);
            if (this.q3 == null) {
                this.q3 = getContext().getResources().getDrawable(2131232211).mutate();
            }
            int w02 = jwb.w0(jwb.b9, ewbVar);
            if (this.r3 != w02) {
                Drawable drawable = this.q3;
                this.r3 = w02;
                drawable.setColorFilter(new PorterDuffColorFilter(w02, PorterDuff.Mode.SRC_IN));
            }
            this.q3.setBounds((int) (rectF.left + am.M(4.0f)), (int) (rectF.top + am.M(2.66f)), (int) (rectF.left + am.M(13.66f)), (int) (rectF.top + am.M(12.32f)));
            this.q3.draw(canvas2);
        }
        super.dispatchDraw(canvas2);
        if (i > 0) {
            canvas2.save();
            RectF rectF2 = am.P;
            rectF2.set(0.0f, 0.0f, getWidth(), am.M(12.0f));
            this.o3.r(canvas2, rectF2, 1, d);
            canvas2.restore();
            canvas2.restore();
        }
    }
}
