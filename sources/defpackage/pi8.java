package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class pi8 extends rb9 {
    public final Drawable i3;
    public final Paint j3;
    public final RectF k3;

    public pi8(Context context) {
        super(context, null);
        Paint paint = new Paint(1);
        this.j3 = paint;
        this.k3 = new RectF();
        setWillNotDraw(false);
        setClipToPadding(false);
        setTranslationY(-pm.M(10.0f));
        oi8 oi8Var = new oi8(this);
        setItemAnimator(oi8Var);
        oi8Var.C = false;
        oi8Var.m = false;
        setPadding(pm.M(12.0f), pm.M(12.0f), pm.M(12.0f), pm.M(6.0f));
        paint.setColor(2130706432);
        this.i3 = context.getResources().getDrawable(2131232560).mutate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int childCount = getChildCount();
        if (childCount > 0) {
            int measuredWidth = getMeasuredWidth() - pm.M(87.0f);
            Drawable drawable = this.i3;
            drawable.setBounds(measuredWidth, 0, drawable.getIntrinsicWidth() + measuredWidth, pm.M(6.0f));
            drawable.draw(canvas);
            int i = Integer.MIN_VALUE;
            int i2 = Integer.MAX_VALUE;
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                i2 = (int) Math.min(i2, Math.floor(childAt.getX()));
                i = (int) Math.max(i, Math.ceil(childAt.getX() + childAt.getMeasuredWidth()));
            }
            if (i2 != Integer.MAX_VALUE && i != Integer.MIN_VALUE) {
                RectF rectF = this.k3;
                rectF.set(i2 - pm.M(6.0f), pm.M(6.0f), pm.M(6.0f) + i, pm.M(103.0f));
                canvas.drawRoundRect(rectF, pm.M(8.0f), pm.M(8.0f), this.j3);
            }
        }
    }
}
