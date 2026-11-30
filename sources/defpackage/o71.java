package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class o71 extends FrameLayout {
    public final xg2 a;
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
        xg2 xg2Var = new xg2(21, null, context);
        this.a = xg2Var;
        xg2Var.setDrawBackgroundAsArc(14);
        xg2Var.b(pqb.i7, pqb.g7, pqb.k7);
        View view = new View(getContext());
        view.setOnClickListener(new k1(this, (byte) 29));
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        textView.setGravity(5);
        nrb.X(textView, pqb.n6, null);
        if (sc6.a0) {
            addView(xg2Var, que.d(24, 24.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
            addView(view, que.d(40, 40.0f, 21, 0.0f, 0.0f, 0.0f, 0.0f));
            addView(frameLayout, que.d(-1, -2.0f, 0, 90.0f, 0.0f, 40.0f, 0.0f));
            addView(textView, que.d(69, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
            return;
        }
        addView(xg2Var, que.d(24, 24.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        addView(view, que.d(40, 40.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, que.d(-1, -2.0f, 0, 48.0f, 0.0f, 90.0f, 0.0f));
        addView(textView, que.d(69, -2.0f, 21, 0.0f, 0.0f, 21.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.d) {
            if (sc6.a0) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - gl.M(48.0f), getMeasuredHeight() - 1, pqb.j0);
            } else {
                canvas.drawLine(getMeasuredWidth() - gl.M(90.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, pqb.j0);
            }
        }
    }
}
