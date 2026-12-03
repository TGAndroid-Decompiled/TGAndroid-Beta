package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
public final class bo2 extends ScrollView {
    public final LinearLayout a;
    public final ko2 b;

    public bo2(ko2 ko2Var, Context context, LinearLayout linearLayout) {
        super(context);
        this.b = ko2Var;
        this.a = linearLayout;
        setWillNotDraw(false);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float y = this.a.getY() + pl.M(1.0f);
        int M = pl.M(36.0f);
        RectF rectF = pl.P;
        rectF.set((getMeasuredWidth() - M) / 2.0f, y, (getMeasuredWidth() + M) / 2.0f, pl.M(4.0f) + y);
        wtb.s0.setColor(-10790053);
        canvas.drawRoundRect(rectF, pl.M(2.0f), pl.M(2.0f), wtb.s0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((LinearLayout.LayoutParams) this.b.h1.getLayoutParams()).height = (int) (((View.MeasureSpec.getSize(i) - pl.M(24.0f)) * 0.8333333f) + pl.M(88.0f));
    }
}
