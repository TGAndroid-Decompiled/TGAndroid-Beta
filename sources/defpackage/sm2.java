package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
public final class sm2 extends ScrollView {
    public final LinearLayout a;
    public final cn2 b;

    public sm2(cn2 cn2Var, Context context, LinearLayout linearLayout) {
        super(context);
        this.b = cn2Var;
        this.a = linearLayout;
        setWillNotDraw(false);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float y = this.a.getY() + pm.M(1.0f);
        int M = pm.M(36.0f);
        RectF rectF = pm.P;
        rectF.set((getMeasuredWidth() - M) / 2.0f, y, (getMeasuredWidth() + M) / 2.0f, pm.M(4.0f) + y);
        ave.q0.setColor(-10790053);
        canvas.drawRoundRect(rectF, pm.M(2.0f), pm.M(2.0f), ave.q0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((LinearLayout.LayoutParams) this.b.k1.getLayoutParams()).height = (int) (((View.MeasureSpec.getSize(i) - pm.M(24.0f)) * 0.8333333f) + pm.M(88.0f));
    }
}
