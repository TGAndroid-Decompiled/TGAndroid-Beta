package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
public final class qn2 extends ScrollView {
    public final LinearLayout a;
    public final zn2 b;

    public qn2(zn2 zn2Var, Context context, LinearLayout linearLayout) {
        super(context);
        this.b = zn2Var;
        this.a = linearLayout;
        setWillNotDraw(false);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float y = this.a.getY() + hm.L(1.0f);
        int L = hm.L(36.0f);
        RectF rectF = hm.P;
        rectF.set((getMeasuredWidth() - L) / 2.0f, y, (getMeasuredWidth() + L) / 2.0f, hm.L(4.0f) + y);
        brb.s0.setColor(-10790053);
        canvas.drawRoundRect(rectF, hm.L(2.0f), hm.L(2.0f), brb.s0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((LinearLayout.LayoutParams) this.b.l1.getLayoutParams()).height = (int) (((View.MeasureSpec.getSize(i) - hm.L(24.0f)) * 0.8333333f) + hm.L(88.0f));
    }
}
