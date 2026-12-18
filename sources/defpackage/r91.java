package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class r91 extends FrameLayout {
    public final ck2 a;
    public final FrameLayout b;
    public final TextView c;
    public boolean d;
    public byte e;
    public final byte f;
    public final m91 h;

    public r91(m91 m91Var, Context context, byte b) {
        super(context);
        this.f = b;
        this.h = m91Var;
        ck2 ck2Var = new ck2(21, null, context);
        this.a = ck2Var;
        ck2Var.setDrawBackgroundAsArc(14);
        ck2Var.b(j6c.c7, j6c.a7, j6c.e7);
        View view = new View(getContext());
        view.setOnClickListener(new o91(this, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        textView.setGravity(5);
        m7c.X(textView, j6c.h6, null);
        if (on6.a0) {
            addView(ck2Var, zdf.d(24, 24.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
            addView(view, zdf.d(40, 40.0f, 21, 0.0f, 0.0f, 0.0f, 0.0f));
            addView(frameLayout, zdf.d(-1, -2.0f, 0, 90.0f, 0.0f, 40.0f, 0.0f));
            addView(textView, zdf.d(69, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
            return;
        }
        addView(ck2Var, zdf.d(24, 24.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        addView(view, zdf.d(40, 40.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, zdf.d(-1, -2.0f, 0, 48.0f, 0.0f, 90.0f, 0.0f));
        addView(textView, zdf.d(69, -2.0f, 21, 0.0f, 0.0f, 21.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.d) {
            if (on6.a0) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - cm.M(48.0f), getMeasuredHeight() - 1, j6c.h0);
            } else {
                canvas.drawLine(getMeasuredWidth() - cm.M(90.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, j6c.h0);
            }
        }
    }
}
