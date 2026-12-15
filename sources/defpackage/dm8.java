package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class dm8 extends eg9 {
    public final Drawable g3;
    public final Paint h3;
    public final RectF i3;

    public dm8(Context context) {
        super(context, null);
        Paint paint = new Paint(1);
        this.h3 = paint;
        this.i3 = new RectF();
        setWillNotDraw(false);
        setClipToPadding(false);
        setTranslationY(-bm.M(10.0f));
        cm8 cm8Var = new cm8(this);
        setItemAnimator(cm8Var);
        cm8Var.C = false;
        cm8Var.m = false;
        setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(6.0f));
        paint.setColor(2130706432);
        this.g3 = context.getResources().getDrawable(2131232555).mutate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int childCount = getChildCount();
        if (childCount > 0) {
            int measuredWidth = getMeasuredWidth() - bm.M(87.0f);
            Drawable drawable = this.g3;
            drawable.setBounds(measuredWidth, 0, drawable.getIntrinsicWidth() + measuredWidth, bm.M(6.0f));
            drawable.draw(canvas);
            int i = Integer.MIN_VALUE;
            int i2 = Integer.MAX_VALUE;
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                i2 = (int) Math.min(i2, Math.floor(childAt.getX()));
                i = (int) Math.max(i, Math.ceil(childAt.getX() + childAt.getMeasuredWidth()));
            }
            if (i2 != Integer.MAX_VALUE && i != Integer.MIN_VALUE) {
                RectF rectF = this.i3;
                rectF.set(i2 - bm.M(6.0f), bm.M(6.0f), bm.M(6.0f) + i, bm.M(103.0f));
                canvas.drawRoundRect(rectF, bm.M(8.0f), bm.M(8.0f), this.h3);
            }
        }
    }
}
