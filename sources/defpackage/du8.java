package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class du8 extends oo9 {
    public final Drawable i3;
    public final Paint j3;
    public final RectF k3;

    public du8(Context context) {
        super(context, null);
        Paint paint = new Paint(1);
        this.j3 = paint;
        this.k3 = new RectF();
        setWillNotDraw(false);
        setClipToPadding(false);
        setTranslationY(-an.M(10.0f));
        cu8 cu8Var = new cu8(this);
        setItemAnimator(cu8Var);
        cu8Var.C = false;
        cu8Var.m = false;
        setPadding(an.M(12.0f), an.M(12.0f), an.M(12.0f), an.M(6.0f));
        paint.setColor(2130706432);
        this.i3 = context.getResources().getDrawable(2131232560).mutate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int childCount = getChildCount();
        if (childCount > 0) {
            int measuredWidth = getMeasuredWidth() - an.M(87.0f);
            Drawable drawable = this.i3;
            drawable.setBounds(measuredWidth, 0, drawable.getIntrinsicWidth() + measuredWidth, an.M(6.0f));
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
                rectF.set(i2 - an.M(6.0f), an.M(6.0f), an.M(6.0f) + i, an.M(103.0f));
                canvas.drawRoundRect(rectF, an.M(8.0f), an.M(8.0f), this.j3);
            }
        }
    }
}
