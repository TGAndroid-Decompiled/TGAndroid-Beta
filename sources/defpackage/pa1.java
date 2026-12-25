package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class pa1 extends FrameLayout {
    public final dl2 a;
    public final FrameLayout b;
    public final TextView c;
    public boolean d;
    public byte e;
    public final byte f;
    public final la1 h;

    public pa1(la1 la1Var, Context context, byte b) {
        super(context);
        this.f = b;
        this.h = la1Var;
        dl2 dl2Var = new dl2(21, null, context);
        this.a = dl2Var;
        dl2Var.setDrawBackgroundAsArc(14);
        dl2Var.b(d7c.c7, d7c.a7, d7c.e7);
        View view = new View(getContext());
        view.setOnClickListener(new x91(this, (byte) 1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        textView.setGravity(5);
        f8c.X(textView, d7c.h6, null);
        if (uo6.a0) {
            addView(dl2Var, eff.d(24, 24.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
            addView(view, eff.d(40, 40.0f, 21, 0.0f, 0.0f, 0.0f, 0.0f));
            addView(frameLayout, eff.d(-1, -2.0f, 0, 90.0f, 0.0f, 40.0f, 0.0f));
            addView(textView, eff.d(69, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
            return;
        }
        addView(dl2Var, eff.d(24, 24.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        addView(view, eff.d(40, 40.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, eff.d(-1, -2.0f, 0, 48.0f, 0.0f, 90.0f, 0.0f));
        addView(textView, eff.d(69, -2.0f, 21, 0.0f, 0.0f, 21.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.d) {
            if (uo6.a0) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - cn.M(48.0f), getMeasuredHeight() - 1, d7c.h0);
            } else {
                canvas.drawLine(getMeasuredWidth() - cn.M(90.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, d7c.h0);
            }
        }
    }
}
