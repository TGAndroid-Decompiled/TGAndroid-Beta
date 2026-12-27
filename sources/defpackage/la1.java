package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class la1 extends FrameLayout {
    public final wk2 a;
    public final FrameLayout b;
    public final TextView c;
    public boolean d;
    public byte e;
    public final byte f;
    public final ha1 h;

    public la1(ha1 ha1Var, Context context, byte b) {
        super(context);
        this.f = b;
        this.h = ha1Var;
        wk2 wk2Var = new wk2(21, null, context);
        this.a = wk2Var;
        wk2Var.setDrawBackgroundAsArc(14);
        wk2Var.b(ord.c7, ord.a7, ord.e7);
        View view = new View(getContext());
        view.setOnClickListener(new t91(this, (byte) 1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        textView.setGravity(5);
        qsd.X(textView, ord.h6, null);
        if (qo6.a0) {
            addView(wk2Var, tzg.d(24, 24.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
            addView(view, tzg.d(40, 40.0f, 21, 0.0f, 0.0f, 0.0f, 0.0f));
            addView(frameLayout, tzg.d(-1, -2.0f, 0, 90.0f, 0.0f, 40.0f, 0.0f));
            addView(textView, tzg.d(69, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
            return;
        }
        addView(wk2Var, tzg.d(24, 24.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        addView(view, tzg.d(40, 40.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, tzg.d(-1, -2.0f, 0, 48.0f, 0.0f, 90.0f, 0.0f));
        addView(textView, tzg.d(69, -2.0f, 21, 0.0f, 0.0f, 21.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.d) {
            if (qo6.a0) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - an.M(48.0f), getMeasuredHeight() - 1, ord.h0);
            } else {
                canvas.drawLine(getMeasuredWidth() - an.M(90.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, ord.h0);
            }
        }
    }
}
