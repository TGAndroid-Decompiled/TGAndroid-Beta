package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class a91 extends FrameLayout {
    public final yi2 a;
    public final FrameLayout b;
    public final TextView c;
    public boolean d;
    public byte e;
    public final byte f;
    public final v81 h;

    public a91(v81 v81Var, Context context, byte b) {
        super(context);
        this.f = b;
        this.h = v81Var;
        yi2 yi2Var = new yi2(21, null, context);
        this.a = yi2Var;
        yi2Var.setDrawBackgroundAsArc(14);
        yi2Var.b(cyb.c7, cyb.a7, cyb.e7);
        View view = new View(getContext());
        view.setOnClickListener(new x81(this, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        textView.setGravity(5);
        ezb.X(textView, cyb.h6, null);
        if (hi6.a0) {
            addView(yi2Var, h3f.d(24, 24.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
            addView(view, h3f.d(40, 40.0f, 21, 0.0f, 0.0f, 0.0f, 0.0f));
            addView(frameLayout, h3f.d(-1, -2.0f, 0, 90.0f, 0.0f, 40.0f, 0.0f));
            addView(textView, h3f.d(69, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
            return;
        }
        addView(yi2Var, h3f.d(24, 24.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        addView(view, h3f.d(40, 40.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, h3f.d(-1, -2.0f, 0, 48.0f, 0.0f, 90.0f, 0.0f));
        addView(textView, h3f.d(69, -2.0f, 21, 0.0f, 0.0f, 21.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.d) {
            if (hi6.a0) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - bm.M(48.0f), getMeasuredHeight() - 1, cyb.h0);
            } else {
                canvas.drawLine(getMeasuredWidth() - bm.M(90.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, cyb.h0);
            }
        }
    }
}
