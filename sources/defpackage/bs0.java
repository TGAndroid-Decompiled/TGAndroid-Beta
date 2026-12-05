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

    public bs0(int i, hvb hvbVar, Context context) {
        super(context);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        y5b y5bVar = new y5b(context, 70, 0);
        frameLayout.addView(y5bVar, j0f.c(-1.0f, -1));
        jw4 jw4Var = new jw4(context, 1, 2);
        this.c = jw4Var;
        zv4 zv4Var = jw4Var.b;
        zv4Var.z = lvb.Wk;
        zv4Var.A = lvb.Xk;
        zv4Var.b();
        jw4Var.setStarParticlesView(y5bVar);
        frameLayout.addView(jw4Var, j0f.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        jw4Var.setPaused(false);
        g6b g6bVar = new g6b(i, hvbVar, context);
        this.d = g6bVar;
        x6f.a(g6bVar);
        g6bVar.setOnClickListener(new dya(this, (byte) 6));
        frameLayout.addView(g6bVar, j0f.d(-2, -2.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, j0f.c(150.0f, -1));
        TextView textView = new TextView(context);
        this.b = textView;
        zt2.s(textView, 1, 20.0f);
        int i2 = lvb.j5;
        jwb.X(textView, i2, hvbVar);
        textView.setGravity(17);
        addView(textView, j0f.t(-2, -2, 1, 0, 2, 0, 0));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        jwb.X(textView2, i2, hvbVar);
        textView2.setGravity(17);
        addView(textView2, j0f.t(-2, -2, 1, 0, 9, 0, 18));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 2:
                um umVar = (um) this.e;
                super.dispatchDraw(canvas);
                Paint paint = (Paint) this.d;
                paint.setColor(lvb.v0(lvb.a7, (hvb) this.b));
                td9 td9Var = (td9) this.c;
                float f = 1.0f;
                if (td9Var != null) {
                    if (!td9Var.canScrollVertically(1)) {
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
        addView(frameLayout, j0f.r(-1, -2, 1));
        frameLayout.setClipChildren(false);
        setClipChildren(false);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 22.0f);
        textView.setTypeface(pl.o());
        textView.setGravity(1);
        addView(textView, j0f.q(-2, -2, 0.0f, 1, 16, 20, 16, 0));
        ya6 ya6Var = new ya6(context, null);
        this.c = ya6Var;
        ya6Var.setTextSize(1, 14.0f);
        ya6Var.setLineSpacing(pl.M(2.0f), 1.0f);
        ya6Var.setGravity(1);
        addView(ya6Var, j0f.q(-1, -2, 0.0f, 1, 24, 7, 24, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e = frameLayout2;
        addView(frameLayout2, j0f.r(-1, -2, 1));
        frameLayout2.setClipChildren(false);
    }

    public bs0(Context context, hvb hvbVar) {
        super(context);
        setPadding(pl.M(24.0f), pl.M(21.0f), pl.M(24.0f), pl.M(21.0f));
        setOrientation(1);
        TextView textView = new TextView(context);
        this.b = textView;
        int i = lvb.y6;
        jwb.X(textView, i, hvbVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setTextAlignment(4);
        addView(textView, j0f.k(0.0f, 0.0f, 0.0f, 19.0f, -1, -2));
        ub ubVar = new ub(context, true, hvbVar, (byte) 2);
        this.c = ubVar;
        ubVar.setMinWidth(pl.M(200.0f));
        ubVar.i(ag6.M0(2131746391, null), false, true);
        addView(ubVar, j0f.r(-2, 44, 17));
        u8 u8Var = new u8(context, hvbVar);
        this.d = u8Var;
        jwb.X(u8Var, i, hvbVar);
        u8Var.setText(ag6.M0(2131746377, null));
        u8Var.setTextSize(1, 14.0f);
        u8Var.setTextAlignment(4);
        u8Var.setGravity(17);
        u8Var.setTypeface(pl.o());
        addView(u8Var, j0f.t(165, -2, 17, 0, 17, 0, 12));
        b61 b61Var = new b61(hvbVar, context, false);
        this.e = b61Var;
        b61Var.setMinWidth(pl.M(200.0f));
        addView(b61Var, j0f.r(-2, 44, 17));
    }

    public bs0(Context context, hvb hvbVar, td9 td9Var) {
        super(context);
        this.d = new Paint(1);
        this.e = new um(this);
        this.b = hvbVar;
        this.c = td9Var;
    }
}
