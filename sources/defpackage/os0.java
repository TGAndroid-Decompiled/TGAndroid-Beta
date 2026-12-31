package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class os0 extends LinearLayout {
    public final byte a = 3;
    public final Object b;
    public final View c;
    public final Object d;
    public final Object e;

    public os0(int i, wue wueVar, Context context) {
        super(context);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        t1b t1bVar = new t1b(context, 70, 0);
        frameLayout.addView(t1bVar, g2i.c(-1.0f, -1));
        vv4 vv4Var = new vv4(context, 1, 2);
        this.c = vv4Var;
        lv4 lv4Var = vv4Var.b;
        lv4Var.z = ave.Ok;
        lv4Var.A = ave.Pk;
        lv4Var.b();
        vv4Var.setStarParticlesView(t1bVar);
        frameLayout.addView(vv4Var, g2i.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        vv4Var.setPaused(false);
        b2b b2bVar = new b2b(i, wueVar, context);
        this.d = b2bVar;
        u8i.a(b2bVar);
        b2bVar.setOnClickListener(new nea(this, (byte) 14));
        frameLayout.addView(b2bVar, g2i.d(-2, -2.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, g2i.c(150.0f, -1));
        TextView textView = new TextView(context);
        this.b = textView;
        os2.t(textView, 1, 20.0f);
        int i2 = ave.d5;
        bwe.X(textView, i2, wueVar);
        textView.setGravity(17);
        addView(textView, g2i.t(-2, -2, 1, 0, 2, 0, 0));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        bwe.X(textView2, i2, wueVar);
        textView2.setGravity(17);
        addView(textView2, g2i.t(-2, -2, 1, 0, 9, 0, 18));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 2:
                un unVar = (un) this.e;
                super.dispatchDraw(canvas);
                Paint paint = (Paint) this.d;
                paint.setColor(ave.u0(ave.U6, (wue) this.b));
                rb9 rb9Var = (rb9) this.c;
                float f = 1.0f;
                if (rb9Var != null) {
                    if (!rb9Var.canScrollVertically(1)) {
                        f = 0.0f;
                    }
                    paint.setAlpha((int) (unVar.f(false, f) * 255.0f));
                } else {
                    paint.setAlpha((int) (unVar.f(false, 1.0f) * 255.0f));
                }
                canvas.drawRect(0.0f, 0.0f, getWidth(), pm.i1(), paint);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    public os0(Context context) {
        super(context);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        addView(frameLayout, g2i.r(-1, -2, 1));
        frameLayout.setClipChildren(false);
        setClipChildren(false);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 22.0f);
        textView.setTypeface(pm.o());
        textView.setGravity(1);
        addView(textView, g2i.q(-2, -2, 0.0f, 1, 16, 20, 16, 0));
        aa6 aa6Var = new aa6(context, null);
        this.c = aa6Var;
        aa6Var.setTextSize(1, 14.0f);
        aa6Var.setLineSpacing(pm.M(2.0f), 1.0f);
        aa6Var.setGravity(1);
        addView(aa6Var, g2i.q(-1, -2, 0.0f, 1, 24, 7, 24, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e = frameLayout2;
        addView(frameLayout2, g2i.r(-1, -2, 1));
        frameLayout2.setClipChildren(false);
    }

    public os0(Context context, wue wueVar) {
        super(context);
        setPadding(pm.M(24.0f), pm.M(21.0f), pm.M(24.0f), pm.M(21.0f));
        setOrientation(1);
        TextView textView = new TextView(context);
        this.b = textView;
        int i = ave.s6;
        bwe.X(textView, i, wueVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setTextAlignment(4);
        addView(textView, g2i.k(0.0f, 0.0f, 0.0f, 19.0f, -1, -2));
        xb xbVar = new xb(context, true, wueVar, (byte) 2);
        this.c = xbVar;
        xbVar.setMinWidth(pm.M(200.0f));
        xbVar.i(rf6.M0(2131746248, null), false, true);
        addView(xbVar, g2i.r(-2, 44, 17));
        ns0 ns0Var = new ns0(context, wueVar, (byte) 0);
        this.d = ns0Var;
        bwe.X(ns0Var, i, wueVar);
        ns0Var.setText(rf6.M0(2131746234, null));
        ns0Var.setTextSize(1, 14.0f);
        ns0Var.setTextAlignment(4);
        ns0Var.setGravity(17);
        ns0Var.setTypeface(pm.o());
        addView(ns0Var, g2i.t(165, -2, 17, 0, 17, 0, 12));
        k61 k61Var = new k61(wueVar, context, false);
        this.e = k61Var;
        k61Var.setMinWidth(pm.M(200.0f));
        addView(k61Var, g2i.r(-2, 44, 17));
    }

    public os0(Context context, wue wueVar, rb9 rb9Var) {
        super(context);
        this.d = new Paint(1);
        this.e = new un(this);
        this.b = wueVar;
        this.c = rb9Var;
    }
}
