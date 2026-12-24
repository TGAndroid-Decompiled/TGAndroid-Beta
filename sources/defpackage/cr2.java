package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
public final class cr2 extends ScrollView {
    public final LinearLayout a;
    public final mr2 b;

    public cr2(mr2 mr2Var, Context context, LinearLayout linearLayout) {
        super(context);
        this.b = mr2Var;
        this.a = linearLayout;
        setWillNotDraw(false);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float y = this.a.getY() + cn.M(1.0f);
        int M = cn.M(36.0f);
        RectF rectF = cn.P;
        rectF.set((getMeasuredWidth() - M) / 2.0f, y, (getMeasuredWidth() + M) / 2.0f, cn.M(4.0f) + y);
        l8c.q0.setColor(-10790053);
        canvas.drawRoundRect(rectF, cn.M(2.0f), cn.M(2.0f), l8c.q0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((LinearLayout.LayoutParams) this.b.k1.getLayoutParams()).height = (int) (((View.MeasureSpec.getSize(i) - cn.M(24.0f)) * 0.8333333f) + cn.M(88.0f));
    }
}
