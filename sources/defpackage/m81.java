package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class m81 extends FrameLayout {
    public final ei2 a;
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
        ei2 ei2Var = new ei2(21, null, context);
        this.a = ei2Var;
        ei2Var.setDrawBackgroundAsArc(14);
        ei2Var.b(wtb.i7, wtb.g7, wtb.k7);
        View view = new View(getContext());
        view.setOnClickListener(new v3d(this, (byte) 1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        textView.setGravity(5);
        uub.X(textView, wtb.n6, null);
        if (qf6.a0) {
            addView(ei2Var, sye.d(24, 24.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
            addView(view, sye.d(40, 40.0f, 21, 0.0f, 0.0f, 0.0f, 0.0f));
            addView(frameLayout, sye.d(-1, -2.0f, 0, 90.0f, 0.0f, 40.0f, 0.0f));
            addView(textView, sye.d(69, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
            return;
        }
        addView(ei2Var, sye.d(24, 24.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        addView(view, sye.d(40, 40.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, sye.d(-1, -2.0f, 0, 48.0f, 0.0f, 90.0f, 0.0f));
        addView(textView, sye.d(69, -2.0f, 21, 0.0f, 0.0f, 21.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.d) {
            if (qf6.a0) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - pl.M(48.0f), getMeasuredHeight() - 1, wtb.j0);
            } else {
                canvas.drawLine(getMeasuredWidth() - pl.M(90.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, wtb.j0);
            }
        }
    }
}
