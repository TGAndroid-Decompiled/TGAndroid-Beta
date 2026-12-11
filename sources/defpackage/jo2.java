package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
public final class jo2 extends ScrollView {
    public final LinearLayout a;
    public final to2 b;

    public jo2(to2 to2Var, Context context, LinearLayout linearLayout) {
        super(context);
        this.b = to2Var;
        this.a = linearLayout;
        setWillNotDraw(false);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float y = this.a.getY() + am.M(1.0f);
        int M = am.M(36.0f);
        RectF rectF = am.P;
        rectF.set((getMeasuredWidth() - M) / 2.0f, y, (getMeasuredWidth() + M) / 2.0f, am.M(4.0f) + y);
        jwb.s0.setColor(-10790053);
        canvas.drawRoundRect(rectF, am.M(2.0f), am.M(2.0f), jwb.s0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((LinearLayout.LayoutParams) this.b.h1.getLayoutParams()).height = (int) (((View.MeasureSpec.getSize(i) - am.M(24.0f)) * 0.8333333f) + am.M(88.0f));
    }
}
