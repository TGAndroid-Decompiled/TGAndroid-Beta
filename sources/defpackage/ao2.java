package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
public final class ao2 extends ScrollView {
    public final LinearLayout a;
    public final jo2 b;

    public ao2(jo2 jo2Var, Context context, LinearLayout linearLayout) {
        super(context);
        this.b = jo2Var;
        this.a = linearLayout;
        setWillNotDraw(false);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float y = this.a.getY() + ol.M(1.0f);
        int M = ol.M(36.0f);
        RectF rectF = ol.P;
        rectF.set((getMeasuredWidth() - M) / 2.0f, y, (getMeasuredWidth() + M) / 2.0f, ol.M(4.0f) + y);
        xtb.s0.setColor(-10790053);
        canvas.drawRoundRect(rectF, ol.M(2.0f), ol.M(2.0f), xtb.s0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((LinearLayout.LayoutParams) this.b.h1.getLayoutParams()).height = (int) (((View.MeasureSpec.getSize(i) - ol.M(24.0f)) * 0.8333333f) + ol.M(88.0f));
    }
}
