package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class ra1 extends FrameLayout {
    public final fl2 a;
    public final FrameLayout b;
    public final TextView c;
    public boolean d;
    public byte e;
    public final byte f;
    public final na1 h;

    public ra1(na1 na1Var, Context context, byte b) {
        super(context);
        this.f = b;
        this.h = na1Var;
        fl2 fl2Var = new fl2(21, null, context);
        this.a = fl2Var;
        fl2Var.setDrawBackgroundAsArc(14);
        fl2Var.b(l8c.c7, l8c.a7, l8c.e7);
        View view = new View(getContext());
        view.setOnClickListener(new z91(this, (byte) 1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        textView.setGravity(5);
        n9c.X(textView, l8c.h6, null);
        if (xo6.a0) {
            addView(fl2Var, mgf.d(24, 24.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
            addView(view, mgf.d(40, 40.0f, 21, 0.0f, 0.0f, 0.0f, 0.0f));
            addView(frameLayout, mgf.d(-1, -2.0f, 0, 90.0f, 0.0f, 40.0f, 0.0f));
            addView(textView, mgf.d(69, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
            return;
        }
        addView(fl2Var, mgf.d(24, 24.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        addView(view, mgf.d(40, 40.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, mgf.d(-1, -2.0f, 0, 48.0f, 0.0f, 90.0f, 0.0f));
        addView(textView, mgf.d(69, -2.0f, 21, 0.0f, 0.0f, 21.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.d) {
            if (xo6.a0) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - cn.M(48.0f), getMeasuredHeight() - 1, l8c.h0);
            } else {
                canvas.drawLine(getMeasuredWidth() - cn.M(90.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, l8c.h0);
            }
        }
    }
}
