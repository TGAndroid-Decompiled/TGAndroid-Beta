package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class o71 extends FrameLayout {
    public final yg2 a;
    public final FrameLayout b;
    public final TextView c;
    public boolean d;
    public byte e;
    public final byte f;
    public final k71 h;

    public o71(k71 k71Var, Context context, byte b) {
        super(context);
        this.f = b;
        this.h = k71Var;
        yg2 yg2Var = new yg2(21, null, context);
        this.a = yg2Var;
        yg2Var.setDrawBackgroundAsArc(14);
        yg2Var.b(xrb.i7, xrb.g7, xrb.k7);
        View view = new View(getContext());
        view.setOnClickListener(new s1d(this, (byte) 1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        textView.setGravity(5);
        vsb.X(textView, xrb.n6, null);
        if (xd6.a0) {
            addView(yg2Var, rwe.d(24, 24.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
            addView(view, rwe.d(40, 40.0f, 21, 0.0f, 0.0f, 0.0f, 0.0f));
            addView(frameLayout, rwe.d(-1, -2.0f, 0, 90.0f, 0.0f, 40.0f, 0.0f));
            addView(textView, rwe.d(69, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
            return;
        }
        addView(yg2Var, rwe.d(24, 24.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        addView(view, rwe.d(40, 40.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, rwe.d(-1, -2.0f, 0, 48.0f, 0.0f, 90.0f, 0.0f));
        addView(textView, rwe.d(69, -2.0f, 21, 0.0f, 0.0f, 21.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.d) {
            if (xd6.a0) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - hl.M(48.0f), getMeasuredHeight() - 1, xrb.j0);
            } else {
                canvas.drawLine(getMeasuredWidth() - hl.M(90.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, xrb.j0);
            }
        }
    }
}
