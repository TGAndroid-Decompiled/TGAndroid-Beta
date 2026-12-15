package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class ms0 extends LinearLayout {
    public final byte a = 3;
    public final Object b;
    public final View c;
    public final Object d;
    public final Object e;

    public ms0(int i, rxb rxbVar, Context context) {
        super(context);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        l8b l8bVar = new l8b(context, 70, 0);
        frameLayout.addView(l8bVar, x2f.c(-1.0f, -1));
        ex4 ex4Var = new ex4(context, 1, 2);
        this.c = ex4Var;
        uw4 uw4Var = ex4Var.b;
        uw4Var.z = vxb.Ok;
        uw4Var.A = vxb.Pk;
        uw4Var.b();
        ex4Var.setStarParticlesView(l8bVar);
        frameLayout.addView(ex4Var, x2f.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        ex4Var.setPaused(false);
        t8b t8bVar = new t8b(i, rxbVar, context);
        this.d = t8bVar;
        h9f.a(t8bVar);
        t8bVar.setOnClickListener(new jra(this, (byte) 10));
        frameLayout.addView(t8bVar, x2f.d(-2, -2.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, x2f.c(150.0f, -1));
        TextView textView = new TextView(context);
        this.b = textView;
        zu2.r(textView, 1, 20.0f);
        int i2 = vxb.d5;
        xyb.X(textView, i2, rxbVar);
        textView.setGravity(17);
        addView(textView, x2f.t(-2, -2, 1, 0, 2, 0, 0));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        xyb.X(textView2, i2, rxbVar);
        textView2.setGravity(17);
        addView(textView2, x2f.t(-2, -2, 1, 0, 9, 0, 18));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 2:
                gn gnVar = (gn) this.e;
                super.dispatchDraw(canvas);
                Paint paint = (Paint) this.d;
                paint.setColor(vxb.u0(vxb.U6, (rxb) this.b));
                ag9 ag9Var = (ag9) this.c;
                float f = 1.0f;
                if (ag9Var != null) {
                    if (!ag9Var.canScrollVertically(1)) {
                        f = 0.0f;
                    }
                    paint.setAlpha((int) (gnVar.e(false, f) * 255.0f));
                } else {
                    paint.setAlpha((int) (gnVar.e(false, 1.0f) * 255.0f));
                }
                canvas.drawRect(0.0f, 0.0f, getWidth(), bm.h1(), paint);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    public ms0(Context context) {
        super(context);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        addView(frameLayout, x2f.r(-1, -2, 1));
        frameLayout.setClipChildren(false);
        setClipChildren(false);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 22.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(1);
        addView(textView, x2f.q(-2, -2, 0.0f, 1, 16, 20, 16, 0));
        dd6 dd6Var = new dd6(context, null);
        this.c = dd6Var;
        dd6Var.setTextSize(1, 14.0f);
        dd6Var.setLineSpacing(bm.M(2.0f), 1.0f);
        dd6Var.setGravity(1);
        addView(dd6Var, x2f.q(-1, -2, 0.0f, 1, 24, 7, 24, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e = frameLayout2;
        addView(frameLayout2, x2f.r(-1, -2, 1));
        frameLayout2.setClipChildren(false);
    }

    public ms0(Context context, rxb rxbVar) {
        super(context);
        setPadding(bm.M(24.0f), bm.M(21.0f), bm.M(24.0f), bm.M(21.0f));
        setOrientation(1);
        TextView textView = new TextView(context);
        this.b = textView;
        int i = vxb.s6;
        xyb.X(textView, i, rxbVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setTextAlignment(4);
        addView(textView, x2f.k(0.0f, 0.0f, 0.0f, 19.0f, -1, -2));
        xb xbVar = new xb(context, true, rxbVar, (byte) 2);
        this.c = xbVar;
        xbVar.setMinWidth(bm.M(200.0f));
        xbVar.i(fi6.M0(2131746359, null), false, true);
        addView(xbVar, x2f.r(-2, 44, 17));
        w8 w8Var = new w8(context, rxbVar);
        this.d = w8Var;
        xyb.X(w8Var, i, rxbVar);
        w8Var.setText(fi6.M0(2131746345, null));
        w8Var.setTextSize(1, 14.0f);
        w8Var.setTextAlignment(4);
        w8Var.setGravity(17);
        w8Var.setTypeface(bm.o());
        addView(w8Var, x2f.t(165, -2, 17, 0, 17, 0, 12));
        o61 o61Var = new o61(rxbVar, context, false);
        this.e = o61Var;
        o61Var.setMinWidth(bm.M(200.0f));
        addView(o61Var, x2f.r(-2, 44, 17));
    }

    public ms0(Context context, rxb rxbVar, ag9 ag9Var) {
        super(context);
        this.d = new Paint(1);
        this.e = new gn(this);
        this.b = rxbVar;
        this.c = ag9Var;
    }
}
