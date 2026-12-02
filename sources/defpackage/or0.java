package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class or0 extends LinearLayout {
    public final byte a = 3;
    public final Object b;
    public final View c;
    public final Object d;
    public final Object e;

    public or0(int i, atb atbVar, Context context) {
        super(context);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        t3b t3bVar = new t3b(context, 70, 0);
        frameLayout.addView(t3bVar, vxe.c(-1.0f, -1));
        gv4 gv4Var = new gv4(context, 1, 2);
        this.c = gv4Var;
        wu4 wu4Var = gv4Var.b;
        wu4Var.z = etb.Wk;
        wu4Var.A = etb.Xk;
        wu4Var.b();
        gv4Var.setStarParticlesView(t3bVar);
        frameLayout.addView(gv4Var, vxe.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        gv4Var.setPaused(false);
        b4b b4bVar = new b4b(i, atbVar, context);
        this.d = b4bVar;
        g4f.a(b4bVar);
        b4bVar.setOnClickListener(new nxa(this, (byte) 5));
        frameLayout.addView(b4bVar, vxe.d(-2, -2.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, vxe.c(150.0f, -1));
        TextView textView = new TextView(context);
        this.b = textView;
        et2.s(textView, 1, 20.0f);
        int i2 = etb.j5;
        cub.X(textView, i2, atbVar);
        textView.setGravity(17);
        addView(textView, vxe.t(-2, -2, 1, 0, 2, 0, 0));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        cub.X(textView2, i2, atbVar);
        textView2.setGravity(17);
        addView(textView2, vxe.t(-2, -2, 1, 0, 9, 0, 18));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 2:
                lm lmVar = (lm) this.e;
                super.dispatchDraw(canvas);
                Paint paint = (Paint) this.d;
                paint.setColor(etb.v0(etb.a7, (atb) this.b));
                ub9 ub9Var = (ub9) this.c;
                float f = 1.0f;
                if (ub9Var != null) {
                    if (!ub9Var.canScrollVertically(1)) {
                        f = 0.0f;
                    }
                    paint.setAlpha((int) (lmVar.e(false, f) * 255.0f));
                } else {
                    paint.setAlpha((int) (lmVar.e(false, 1.0f) * 255.0f));
                }
                canvas.drawRect(0.0f, 0.0f, getWidth(), gl.f1(), paint);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    public or0(Context context) {
        super(context);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        addView(frameLayout, vxe.r(-1, -2, 1));
        frameLayout.setClipChildren(false);
        setClipChildren(false);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 22.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(1);
        addView(textView, vxe.q(-2, -2, 0.0f, 1, 16, 20, 16, 0));
        t96 t96Var = new t96(context, null);
        this.c = t96Var;
        t96Var.setTextSize(1, 14.0f);
        t96Var.setLineSpacing(gl.M(2.0f), 1.0f);
        t96Var.setGravity(1);
        addView(t96Var, vxe.q(-1, -2, 0.0f, 1, 24, 7, 24, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e = frameLayout2;
        addView(frameLayout2, vxe.r(-1, -2, 1));
        frameLayout2.setClipChildren(false);
    }

    public or0(Context context, atb atbVar) {
        super(context);
        setPadding(gl.M(24.0f), gl.M(21.0f), gl.M(24.0f), gl.M(21.0f));
        setOrientation(1);
        TextView textView = new TextView(context);
        this.b = textView;
        int i = etb.y6;
        cub.X(textView, i, atbVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setTextAlignment(4);
        addView(textView, vxe.k(0.0f, 0.0f, 0.0f, 19.0f, -1, -2));
        tb tbVar = new tb(context, true, atbVar, (byte) 2);
        this.c = tbVar;
        tbVar.setMinWidth(gl.M(200.0f));
        tbVar.i(ue6.M0(2131746431, null), false, true);
        addView(tbVar, vxe.r(-2, 44, 17));
        t8 t8Var = new t8(context, atbVar);
        this.d = t8Var;
        cub.X(t8Var, i, atbVar);
        t8Var.setText(ue6.M0(2131746417, null));
        t8Var.setTextSize(1, 14.0f);
        t8Var.setTextAlignment(4);
        t8Var.setGravity(17);
        t8Var.setTypeface(gl.o());
        addView(t8Var, vxe.t(165, -2, 17, 0, 17, 0, 12));
        o51 o51Var = new o51(atbVar, context, false);
        this.e = o51Var;
        o51Var.setMinWidth(gl.M(200.0f));
        addView(o51Var, vxe.r(-2, 44, 17));
    }

    public or0(Context context, atb atbVar, ub9 ub9Var) {
        super(context);
        this.d = new Paint(1);
        this.e = new lm(this);
        this.b = atbVar;
        this.c = ub9Var;
    }
}
