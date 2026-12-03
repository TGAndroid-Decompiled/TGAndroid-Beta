package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class bs0 extends LinearLayout {
    public final byte a = 3;
    public final Object b;
    public final View c;
    public final Object d;
    public final Object e;

    public bs0(int i, stb stbVar, Context context) {
        super(context);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        m4b m4bVar = new m4b(context, 70, 0);
        frameLayout.addView(m4bVar, sye.c(-1.0f, -1));
        bw4 bw4Var = new bw4(context, 1, 2);
        this.c = bw4Var;
        rv4 rv4Var = bw4Var.b;
        rv4Var.z = wtb.Wk;
        rv4Var.A = wtb.Xk;
        rv4Var.b();
        bw4Var.setStarParticlesView(m4bVar);
        frameLayout.addView(bw4Var, sye.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        bw4Var.setPaused(false);
        u4b u4bVar = new u4b(i, stbVar, context);
        this.d = u4bVar;
        d5f.a(u4bVar);
        u4bVar.setOnClickListener(new gya(this, (byte) 5));
        frameLayout.addView(u4bVar, sye.d(-2, -2.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, sye.c(150.0f, -1));
        TextView textView = new TextView(context);
        this.b = textView;
        zt2.s(textView, 1, 20.0f);
        int i2 = wtb.j5;
        uub.X(textView, i2, stbVar);
        textView.setGravity(17);
        addView(textView, sye.t(-2, -2, 1, 0, 2, 0, 0));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        uub.X(textView2, i2, stbVar);
        textView2.setGravity(17);
        addView(textView2, sye.t(-2, -2, 1, 0, 9, 0, 18));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 2:
                um umVar = (um) this.e;
                super.dispatchDraw(canvas);
                Paint paint = (Paint) this.d;
                paint.setColor(wtb.v0(wtb.a7, (stb) this.b));
                mc9 mc9Var = (mc9) this.c;
                float f = 1.0f;
                if (mc9Var != null) {
                    if (!mc9Var.canScrollVertically(1)) {
                        f = 0.0f;
                    }
                    paint.setAlpha((int) (umVar.e(false, f) * 255.0f));
                } else {
                    paint.setAlpha((int) (umVar.e(false, 1.0f) * 255.0f));
                }
                canvas.drawRect(0.0f, 0.0f, getWidth(), pl.g1(), paint);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    public bs0(Context context) {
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
        textView.setTypeface(pl.o());
        textView.setGravity(1);
        addView(textView, sye.q(-2, -2, 0.0f, 1, 16, 20, 16, 0));
        oa6 oa6Var = new oa6(context, null);
        this.c = oa6Var;
        oa6Var.setTextSize(1, 14.0f);
        oa6Var.setLineSpacing(pl.M(2.0f), 1.0f);
        oa6Var.setGravity(1);
        addView(oa6Var, sye.q(-1, -2, 0.0f, 1, 24, 7, 24, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e = frameLayout2;
        addView(frameLayout2, sye.r(-1, -2, 1));
        frameLayout2.setClipChildren(false);
    }

    public bs0(Context context, stb stbVar) {
        super(context);
        setPadding(pl.M(24.0f), pl.M(21.0f), pl.M(24.0f), pl.M(21.0f));
        setOrientation(1);
        TextView textView = new TextView(context);
        this.b = textView;
        int i = wtb.y6;
        uub.X(textView, i, stbVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setTextAlignment(4);
        addView(textView, sye.k(0.0f, 0.0f, 0.0f, 19.0f, -1, -2));
        ub ubVar = new ub(context, true, stbVar, (byte) 2);
        this.c = ubVar;
        ubVar.setMinWidth(pl.M(200.0f));
        ubVar.i(qf6.M0(2131746431, null), false, true);
        addView(ubVar, sye.r(-2, 44, 17));
        t8 t8Var = new t8(context, stbVar);
        this.d = t8Var;
        uub.X(t8Var, i, stbVar);
        t8Var.setText(qf6.M0(2131746417, null));
        t8Var.setTextSize(1, 14.0f);
        t8Var.setTextAlignment(4);
        t8Var.setGravity(17);
        t8Var.setTypeface(pl.o());
        addView(t8Var, sye.t(165, -2, 17, 0, 17, 0, 12));
        b61 b61Var = new b61(stbVar, context, false);
        this.e = b61Var;
        b61Var.setMinWidth(pl.M(200.0f));
        addView(b61Var, sye.r(-2, 44, 17));
    }

    public bs0(Context context, stb stbVar, mc9 mc9Var) {
        super(context);
        this.d = new Paint(1);
        this.e = new um(this);
        this.b = stbVar;
        this.c = mc9Var;
    }
}
