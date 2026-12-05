package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class m81 extends FrameLayout {
    public final di2 a;
    public final FrameLayout b;
    public final TextView c;
    public boolean d;
    public byte e;
    public final byte f;
    public final i81 h;

    public m81(i81 i81Var, Context context, byte b) {
        super(context);
        this.f = b;
        this.h = i81Var;
        di2 di2Var = new di2(21, null, context);
        this.a = di2Var;
        di2Var.setDrawBackgroundAsArc(14);
        di2Var.b(lvb.i7, lvb.g7, lvb.k7);
        View view = new View(getContext());
        view.setOnClickListener(new k1(this, (byte) 29));
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        textView.setGravity(5);
        jwb.X(textView, lvb.n6, null);
        if (ag6.a0) {
            addView(di2Var, j0f.d(24, 24.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
            addView(view, j0f.d(40, 40.0f, 21, 0.0f, 0.0f, 0.0f, 0.0f));
            addView(frameLayout, j0f.d(-1, -2.0f, 0, 90.0f, 0.0f, 40.0f, 0.0f));
            addView(textView, j0f.d(69, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
            return;
        }
        addView(di2Var, j0f.d(24, 24.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        addView(view, j0f.d(40, 40.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, j0f.d(-1, -2.0f, 0, 48.0f, 0.0f, 90.0f, 0.0f));
        addView(textView, j0f.d(69, -2.0f, 21, 0.0f, 0.0f, 21.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.d) {
            if (ag6.a0) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - pl.M(48.0f), getMeasuredHeight() - 1, lvb.j0);
            } else {
                canvas.drawLine(getMeasuredWidth() - pl.M(90.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, lvb.j0);
            }
        }
    }
}
