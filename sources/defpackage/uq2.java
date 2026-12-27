package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
public final class uq2 extends ScrollView {
    public final LinearLayout a;
    public final er2 b;

    public uq2(er2 er2Var, Context context, LinearLayout linearLayout) {
        super(context);
        this.b = er2Var;
        this.a = linearLayout;
        setWillNotDraw(false);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float y = this.a.getY() + an.M(1.0f);
        int M = an.M(36.0f);
        RectF rectF = an.P;
        rectF.set((getMeasuredWidth() - M) / 2.0f, y, (getMeasuredWidth() + M) / 2.0f, an.M(4.0f) + y);
        ord.q0.setColor(-10790053);
        canvas.drawRoundRect(rectF, an.M(2.0f), an.M(2.0f), ord.q0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((LinearLayout.LayoutParams) this.b.k1.getLayoutParams()).height = (int) (((View.MeasureSpec.getSize(i) - an.M(24.0f)) * 0.8333333f) + an.M(88.0f));
    }
}
