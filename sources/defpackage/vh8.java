package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class vh8 extends tb9 {
    public final Drawable f3;
    public final Paint g3;
    public final RectF h3;

    public vh8(Context context) {
        super(context, null);
        Paint paint = new Paint(1);
        this.g3 = paint;
        this.h3 = new RectF();
        setWillNotDraw(false);
        setClipToPadding(false);
        setTranslationY(-gl.M(10.0f));
        uh8 uh8Var = new uh8(this);
        setItemAnimator(uh8Var);
        uh8Var.C = false;
        uh8Var.m = false;
        setPadding(gl.M(12.0f), gl.M(12.0f), gl.M(12.0f), gl.M(6.0f));
        paint.setColor(2130706432);
        this.f3 = context.getResources().getDrawable(2131232548).mutate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int childCount = getChildCount();
        if (childCount > 0) {
            int measuredWidth = getMeasuredWidth() - gl.M(87.0f);
            Drawable drawable = this.f3;
            drawable.setBounds(measuredWidth, 0, drawable.getIntrinsicWidth() + measuredWidth, gl.M(6.0f));
            drawable.draw(canvas);
            int i = Integer.MIN_VALUE;
            int i2 = Integer.MAX_VALUE;
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                i2 = (int) Math.min(i2, Math.floor(childAt.getX()));
                i = (int) Math.max(i, Math.ceil(childAt.getX() + childAt.getMeasuredWidth()));
            }
            if (i2 != Integer.MAX_VALUE && i != Integer.MIN_VALUE) {
                RectF rectF = this.h3;
                rectF.set(i2 - gl.M(6.0f), gl.M(6.0f), gl.M(6.0f) + i, gl.M(103.0f));
                canvas.drawRoundRect(rectF, gl.M(8.0f), gl.M(8.0f), this.g3);
            }
        }
    }
}
