package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class sl8 extends kf9 {
    public final Drawable i3;
    public final Paint j3;
    public final RectF k3;

    public sl8(Context context) {
        super(context, null);
        Paint paint = new Paint(1);
        this.j3 = paint;
        this.k3 = new RectF();
        setWillNotDraw(false);
        setClipToPadding(false);
        setTranslationY(-nm.M(10.0f));
        rl8 rl8Var = new rl8(this);
        setItemAnimator(rl8Var);
        rl8Var.C = false;
        rl8Var.m = false;
        setPadding(nm.M(12.0f), nm.M(12.0f), nm.M(12.0f), nm.M(6.0f));
        paint.setColor(2130706432);
        this.i3 = context.getResources().getDrawable(2131232560).mutate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int childCount = getChildCount();
        if (childCount > 0) {
            int measuredWidth = getMeasuredWidth() - nm.M(87.0f);
            Drawable drawable = this.i3;
            drawable.setBounds(measuredWidth, 0, drawable.getIntrinsicWidth() + measuredWidth, nm.M(6.0f));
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
                rectF.set(i2 - nm.M(6.0f), nm.M(6.0f), nm.M(6.0f) + i, nm.M(103.0f));
                canvas.drawRoundRect(rectF, nm.M(8.0f), nm.M(8.0f), this.j3);
            }
        }
    }
}
