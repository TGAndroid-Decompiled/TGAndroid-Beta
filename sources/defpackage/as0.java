package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class as0 extends LinearLayout {
    public final byte a = 3;
    public final Object b;
    public final View c;
    public final Object d;
    public final Object e;

    public as0(int i, rtb rtbVar, Context context) {
        super(context);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        l4b l4bVar = new l4b(context, 70, 0);
        frameLayout.addView(l4bVar, sye.c(-1.0f, -1));
        zv4 zv4Var = new zv4(context, 1, 2);
        this.c = zv4Var;
        pv4 pv4Var = zv4Var.b;
        pv4Var.z = wtb.Wk;
        pv4Var.A = wtb.Xk;
        pv4Var.b();
        zv4Var.setStarParticlesView(l4bVar);
        frameLayout.addView(zv4Var, sye.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        zv4Var.setPaused(false);
        t4b t4bVar = new t4b(i, rtbVar, context);
        this.d = t4bVar;
        d5f.a(t4bVar);
        t4bVar.setOnClickListener(new fya(this, (byte) 5));
        frameLayout.addView(t4bVar, sye.d(-2, -2.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, sye.c(150.0f, -1));
        TextView textView = new TextView(context);
        this.b = textView;
        wt2.t(textView, 1, 20.0f);
        int i2 = wtb.j5;
        uub.X(textView, i2, rtbVar);
        textView.setGravity(17);
        addView(textView, sye.t(-2, -2, 1, 0, 2, 0, 0));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        uub.X(textView2, i2, rtbVar);
        textView2.setGravity(17);
        addView(textView2, sye.t(-2, -2, 1, 0, 9, 0, 18));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 2:
                tm tmVar = (tm) this.e;
                super.dispatchDraw(canvas);
                Paint paint = (Paint) this.d;
                paint.setColor(wtb.v0(wtb.a7, (rtb) this.b));
                lc9 lc9Var = (lc9) this.c;
                float f = 1.0f;
                if (lc9Var != null) {
                    if (!lc9Var.canScrollVertically(1)) {
                        f = 0.0f;
                    }
                    paint.setAlpha((int) (tmVar.e(false, f) * 255.0f));
                } else {
                    paint.setAlpha((int) (tmVar.e(false, 1.0f) * 255.0f));
                }
                canvas.drawRect(0.0f, 0.0f, getWidth(), ol.f1(), paint);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    public as0(Context context) {
        super(context);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        addView(frameLayout, sye.r(-1, -2, 1));
        frameLayout.setClipChildren(false);
        setClipChildren(false);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 22.0f);
        textView.setTypeface(ol.o());
        textView.setGravity(1);
        addView(textView, sye.q(-2, -2, 0.0f, 1, 16, 20, 16, 0));
        ma6 ma6Var = new ma6(context, null);
        this.c = ma6Var;
        ma6Var.setTextSize(1, 14.0f);
        ma6Var.setLineSpacing(ol.M(2.0f), 1.0f);
        ma6Var.setGravity(1);
        addView(ma6Var, sye.q(-1, -2, 0.0f, 1, 24, 7, 24, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e = frameLayout2;
        addView(frameLayout2, sye.r(-1, -2, 1));
        frameLayout2.setClipChildren(false);
    }

    public as0(Context context, rtb rtbVar) {
        super(context);
        setPadding(ol.M(24.0f), ol.M(21.0f), ol.M(24.0f), ol.M(21.0f));
        setOrientation(1);
        TextView textView = new TextView(context);
        this.b = textView;
        int i = wtb.y6;
        uub.X(textView, i, rtbVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setTextAlignment(4);
        addView(textView, sye.k(0.0f, 0.0f, 0.0f, 19.0f, -1, -2));
        ub ubVar = new ub(context, true, rtbVar, (byte) 2);
        this.c = ubVar;
        ubVar.setMinWidth(ol.M(200.0f));
        ubVar.i(of6.M0(2131746431, null), false, true);
        addView(ubVar, sye.r(-2, 44, 17));
        t8 t8Var = new t8(context, rtbVar);
        this.d = t8Var;
        uub.X(t8Var, i, rtbVar);
        t8Var.setText(of6.M0(2131746417, null));
        t8Var.setTextSize(1, 14.0f);
        t8Var.setTextAlignment(4);
        t8Var.setGravity(17);
        t8Var.setTypeface(ol.o());
        addView(t8Var, sye.t(165, -2, 17, 0, 17, 0, 12));
        a61 a61Var = new a61(rtbVar, context, false);
        this.e = a61Var;
        a61Var.setMinWidth(ol.M(200.0f));
        addView(a61Var, sye.r(-2, 44, 17));
    }

    public as0(Context context, rtb rtbVar, lc9 lc9Var) {
        super(context);
        this.d = new Paint(1);
        this.e = new tm(this);
        this.b = rtbVar;
        this.c = lc9Var;
    }
}
