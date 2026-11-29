package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class o81 extends FrameLayout {
    public final vh2 a;
    public final FrameLayout b;
    public final TextView c;
    public boolean d;
    public byte e;
    public final byte f;
    public final j81 h;

    public o81(j81 j81Var, Context context, byte b) {
        super(context);
        this.f = b;
        this.h = j81Var;
        vh2 vh2Var = new vh2(21, null, context);
        this.a = vh2Var;
        vh2Var.setDrawBackgroundAsArc(14);
        vh2Var.b(brb.i7, brb.g7, brb.k7);
        View view = new View(getContext());
        view.setOnClickListener(new l81(this, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        textView.setGravity(5);
        asb.X(textView, brb.n6, null);
        if (nd6.a0) {
            addView(vh2Var, dve.d(24, 24.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
            addView(view, dve.d(40, 40.0f, 21, 0.0f, 0.0f, 0.0f, 0.0f));
            addView(frameLayout, dve.d(-1, -2.0f, 0, 90.0f, 0.0f, 40.0f, 0.0f));
            addView(textView, dve.d(69, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
            return;
        }
        addView(vh2Var, dve.d(24, 24.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        addView(view, dve.d(40, 40.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, dve.d(-1, -2.0f, 0, 48.0f, 0.0f, 90.0f, 0.0f));
        addView(textView, dve.d(69, -2.0f, 21, 0.0f, 0.0f, 21.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.d) {
            if (nd6.a0) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - hm.L(48.0f), getMeasuredHeight() - 1, brb.j0);
            } else {
                canvas.drawLine(getMeasuredWidth() - hm.L(90.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, brb.j0);
            }
        }
    }
}
