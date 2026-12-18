package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class ft0 extends LinearLayout {
    public final TextView a;
    public final TextView b;
    public boolean c;

    public ft0(Context context) {
        super(context);
        int i;
        setPadding(cm.M(22.0f), 0, cm.M(22.0f), 0);
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 16.0f);
        m7c.X(textView, j6c.d5, null);
        if (on6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i);
        addView(textView, zdf.t(-1, -2, 51, 0, 7, 0, 0));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        textView2.setTextSize(1, 13.0f);
        m7c.X(textView2, j6c.k5, null);
        textView2.setGravity(on6.a0 ? 5 : 3);
        addView(textView2, zdf.t(-1, -2, 51, 0, 4, 0, 0));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.c) {
            canvas.drawRect(getPaddingLeft(), getHeight() - 1, getWidth(), getHeight(), j6c.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(56.0f), 1073741824));
    }
}
