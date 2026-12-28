package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
public final class fo2 extends ScrollView {
    public final LinearLayout a;
    public final po2 b;

    public fo2(po2 po2Var, Context context, LinearLayout linearLayout) {
        super(context);
        this.b = po2Var;
        this.a = linearLayout;
        setWillNotDraw(false);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float y = this.a.getY() + nm.M(1.0f);
        int M = nm.M(36.0f);
        RectF rectF = nm.P;
        rectF.set((getMeasuredWidth() - M) / 2.0f, y, (getMeasuredWidth() + M) / 2.0f, nm.M(4.0f) + y);
        aje.q0.setColor(-10790053);
        canvas.drawRoundRect(rectF, nm.M(2.0f), nm.M(2.0f), aje.q0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((LinearLayout.LayoutParams) this.b.k1.getLayoutParams()).height = (int) (((View.MeasureSpec.getSize(i) - nm.M(24.0f)) * 0.8333333f) + nm.M(88.0f));
    }
}
