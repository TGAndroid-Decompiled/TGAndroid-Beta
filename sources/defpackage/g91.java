package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class g91 extends FrameLayout {
    public final ji2 a;
    public final FrameLayout b;
    public final TextView c;
    public boolean d;
    public byte e;
    public final byte f;
    public final c91 h;

    public g91(c91 c91Var, Context context, byte b) {
        super(context);
        this.f = b;
        this.h = c91Var;
        ji2 ji2Var = new ji2(21, null, context);
        this.a = ji2Var;
        ji2Var.setDrawBackgroundAsArc(14);
        ji2Var.b(aje.c7, aje.a7, aje.e7);
        View view = new View(getContext());
        view.setOnClickListener(new o81(this, (byte) 1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        textView.setGravity(5);
        cke.X(textView, aje.h6, null);
        if (ki6.a0) {
            addView(ji2Var, nqh.d(24, 24.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
            addView(view, nqh.d(40, 40.0f, 21, 0.0f, 0.0f, 0.0f, 0.0f));
            addView(frameLayout, nqh.d(-1, -2.0f, 0, 90.0f, 0.0f, 40.0f, 0.0f));
            addView(textView, nqh.d(69, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
            return;
        }
        addView(ji2Var, nqh.d(24, 24.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        addView(view, nqh.d(40, 40.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, nqh.d(-1, -2.0f, 0, 48.0f, 0.0f, 90.0f, 0.0f));
        addView(textView, nqh.d(69, -2.0f, 21, 0.0f, 0.0f, 21.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.d) {
            if (ki6.a0) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - nm.M(48.0f), getMeasuredHeight() - 1, aje.h0);
            } else {
                canvas.drawLine(getMeasuredWidth() - nm.M(90.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, aje.h0);
            }
        }
    }
}
