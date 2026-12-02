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

    public as0(int i, stb stbVar, Context context) {
        super(context);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        m4b m4bVar = new m4b(context, 70, 0);
        frameLayout.addView(m4bVar, tye.c(-1.0f, -1));
        aw4 aw4Var = new aw4(context, 1, 2);
        this.c = aw4Var;
        qv4 qv4Var = aw4Var.b;
        qv4Var.z = xtb.Wk;
        qv4Var.A = xtb.Xk;
        qv4Var.b();
        aw4Var.setStarParticlesView(m4bVar);
        frameLayout.addView(aw4Var, tye.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        aw4Var.setPaused(false);
        u4b u4bVar = new u4b(i, stbVar, context);
        this.d = u4bVar;
        e5f.a(u4bVar);
        u4bVar.setOnClickListener(new gya(this, (byte) 5));
        frameLayout.addView(u4bVar, tye.d(-2, -2.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, tye.c(150.0f, -1));
        TextView textView = new TextView(context);
        this.b = textView;
        wt2.t(textView, 1, 20.0f);
        int i2 = xtb.j5;
        vub.X(textView, i2, stbVar);
        textView.setGravity(17);
        addView(textView, tye.t(-2, -2, 1, 0, 2, 0, 0));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        vub.X(textView2, i2, stbVar);
        textView2.setGravity(17);
        addView(textView2, tye.t(-2, -2, 1, 0, 9, 0, 18));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 2:
                tm tmVar = (tm) this.e;
                super.dispatchDraw(canvas);
                Paint paint = (Paint) this.d;
                paint.setColor(xtb.v0(xtb.a7, (stb) this.b));
                mc9 mc9Var = (mc9) this.c;
                float f = 1.0f;
                if (mc9Var != null) {
                    if (!mc9Var.canScrollVertically(1)) {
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
        addView(frameLayout, tye.r(-1, -2, 1));
        frameLayout.setClipChildren(false);
        setClipChildren(false);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 22.0f);
        textView.setTypeface(ol.o());
        textView.setGravity(1);
        addView(textView, tye.q(-2, -2, 0.0f, 1, 16, 20, 16, 0));
        na6 na6Var = new na6(context, null);
        this.c = na6Var;
        na6Var.setTextSize(1, 14.0f);
        na6Var.setLineSpacing(ol.M(2.0f), 1.0f);
        na6Var.setGravity(1);
        addView(na6Var, tye.q(-1, -2, 0.0f, 1, 24, 7, 24, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e = frameLayout2;
        addView(frameLayout2, tye.r(-1, -2, 1));
        frameLayout2.setClipChildren(false);
    }

    public as0(Context context, stb stbVar) {
        super(context);
        setPadding(ol.M(24.0f), ol.M(21.0f), ol.M(24.0f), ol.M(21.0f));
        setOrientation(1);
        TextView textView = new TextView(context);
        this.b = textView;
        int i = xtb.y6;
        vub.X(textView, i, stbVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setTextAlignment(4);
        addView(textView, tye.k(0.0f, 0.0f, 0.0f, 19.0f, -1, -2));
        ub ubVar = new ub(context, true, stbVar, (byte) 2);
        this.c = ubVar;
        ubVar.setMinWidth(ol.M(200.0f));
        ubVar.i(pf6.M0(2131746431, null), false, true);
        addView(ubVar, tye.r(-2, 44, 17));
        t8 t8Var = new t8(context, stbVar);
        this.d = t8Var;
        vub.X(t8Var, i, stbVar);
        t8Var.setText(pf6.M0(2131746417, null));
        t8Var.setTextSize(1, 14.0f);
        t8Var.setTextAlignment(4);
        t8Var.setGravity(17);
        t8Var.setTypeface(ol.o());
        addView(t8Var, tye.t(165, -2, 17, 0, 17, 0, 12));
        a61 a61Var = new a61(stbVar, context, false);
        this.e = a61Var;
        a61Var.setMinWidth(ol.M(200.0f));
        addView(a61Var, tye.r(-2, 44, 17));
    }

    public as0(Context context, stb stbVar, mc9 mc9Var) {
        super(context);
        this.d = new Paint(1);
        this.e = new tm(this);
        this.b = stbVar;
        this.c = mc9Var;
    }
}
