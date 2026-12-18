package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class us8 extends bn9 {
    public final Drawable j3;
    public final Paint k3;
    public final RectF l3;

    public us8(Context context) {
        super(context, null);
        Paint paint = new Paint(1);
        this.k3 = paint;
        this.l3 = new RectF();
        setWillNotDraw(false);
        setClipToPadding(false);
        setTranslationY(-cm.M(10.0f));
        ts8 ts8Var = new ts8(this);
        setItemAnimator(ts8Var);
        ts8Var.C = false;
        ts8Var.m = false;
        setPadding(cm.M(12.0f), cm.M(12.0f), cm.M(12.0f), cm.M(6.0f));
        paint.setColor(2130706432);
        this.j3 = context.getResources().getDrawable(2131232559).mutate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int childCount = getChildCount();
        if (childCount > 0) {
            int measuredWidth = getMeasuredWidth() - cm.M(87.0f);
            Drawable drawable = this.j3;
            drawable.setBounds(measuredWidth, 0, drawable.getIntrinsicWidth() + measuredWidth, cm.M(6.0f));
            drawable.draw(canvas);
            int i = Integer.MIN_VALUE;
            int i2 = Integer.MAX_VALUE;
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                i2 = (int) Math.min(i2, Math.floor(childAt.getX()));
                i = (int) Math.max(i, Math.ceil(childAt.getX() + childAt.getMeasuredWidth()));
            }
            if (i2 != Integer.MAX_VALUE && i != Integer.MIN_VALUE) {
                RectF rectF = this.l3;
                rectF.set(i2 - cm.M(6.0f), cm.M(6.0f), cm.M(6.0f) + i, cm.M(103.0f));
                canvas.drawRoundRect(rectF, cm.M(8.0f), cm.M(8.0f), this.k3);
            }
        }
    }
}
