package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
public final class eo2 extends ScrollView {
    public final LinearLayout a;
    public final oo2 b;

    public eo2(oo2 oo2Var, Context context, LinearLayout linearLayout) {
        super(context);
        this.b = oo2Var;
        this.a = linearLayout;
        setWillNotDraw(false);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float y = this.a.getY() + ul.M(1.0f);
        int M = ul.M(36.0f);
        RectF rectF = ul.P;
        rectF.set((getMeasuredWidth() - M) / 2.0f, y, (getMeasuredWidth() + M) / 2.0f, ul.M(4.0f) + y);
        svb.s0.setColor(-10790053);
        canvas.drawRoundRect(rectF, ul.M(2.0f), ul.M(2.0f), svb.s0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((LinearLayout.LayoutParams) this.b.h1.getLayoutParams()).height = (int) (((View.MeasureSpec.getSize(i) - ul.M(24.0f)) * 0.8333333f) + ul.M(88.0f));
    }
}
