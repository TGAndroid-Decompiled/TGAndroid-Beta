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

    public or0(int i, vsb vsbVar, Context context) {
        super(context);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        p3b p3bVar = new p3b(context, 70, 0);
        frameLayout.addView(p3bVar, rxe.c(-1.0f, -1));
        gv4 gv4Var = new gv4(context, 1, 2);
        this.c = gv4Var;
        wu4 wu4Var = gv4Var.b;
        wu4Var.z = zsb.Wk;
        wu4Var.A = zsb.Xk;
        wu4Var.b();
        gv4Var.setStarParticlesView(p3bVar);
        frameLayout.addView(gv4Var, rxe.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        gv4Var.setPaused(false);
        x3b x3bVar = new x3b(i, vsbVar, context);
        this.d = x3bVar;
        c4f.a(x3bVar);
        x3bVar.setOnClickListener(new jxa(this, (byte) 5));
        frameLayout.addView(x3bVar, rxe.d(-2, -2.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, rxe.c(150.0f, -1));
        TextView textView = new TextView(context);
        this.b = textView;
        et2.s(textView, 1, 20.0f);
        int i2 = zsb.j5;
        xtb.X(textView, i2, vsbVar);
        textView.setGravity(17);
        addView(textView, rxe.t(-2, -2, 1, 0, 2, 0, 0));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        xtb.X(textView2, i2, vsbVar);
        textView2.setGravity(17);
        addView(textView2, rxe.t(-2, -2, 1, 0, 9, 0, 18));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 2:
                lm lmVar = (lm) this.e;
                super.dispatchDraw(canvas);
                Paint paint = (Paint) this.d;
                paint.setColor(zsb.v0(zsb.a7, (vsb) this.b));
                qb9 qb9Var = (qb9) this.c;
                float f = 1.0f;
                if (qb9Var != null) {
                    if (!qb9Var.canScrollVertically(1)) {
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
        addView(frameLayout, rxe.r(-1, -2, 1));
        frameLayout.setClipChildren(false);
        setClipChildren(false);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 22.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(1);
        addView(textView, rxe.q(-2, -2, 0.0f, 1, 16, 20, 16, 0));
        t96 t96Var = new t96(context, null);
        this.c = t96Var;
        t96Var.setTextSize(1, 14.0f);
        t96Var.setLineSpacing(gl.M(2.0f), 1.0f);
        t96Var.setGravity(1);
        addView(t96Var, rxe.q(-1, -2, 0.0f, 1, 24, 7, 24, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e = frameLayout2;
        addView(frameLayout2, rxe.r(-1, -2, 1));
        frameLayout2.setClipChildren(false);
    }

    public or0(Context context, vsb vsbVar) {
        super(context);
        setPadding(gl.M(24.0f), gl.M(21.0f), gl.M(24.0f), gl.M(21.0f));
        setOrientation(1);
        TextView textView = new TextView(context);
        this.b = textView;
        int i = zsb.y6;
        xtb.X(textView, i, vsbVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setTextAlignment(4);
        addView(textView, rxe.k(0.0f, 0.0f, 0.0f, 19.0f, -1, -2));
        tb tbVar = new tb(context, true, vsbVar, (byte) 2);
        this.c = tbVar;
        tbVar.setMinWidth(gl.M(200.0f));
        tbVar.i(ue6.M0(2131746436, null), false, true);
        addView(tbVar, rxe.r(-2, 44, 17));
        t8 t8Var = new t8(context, vsbVar);
        this.d = t8Var;
        xtb.X(t8Var, i, vsbVar);
        t8Var.setText(ue6.M0(2131746422, null));
        t8Var.setTextSize(1, 14.0f);
        t8Var.setTextAlignment(4);
        t8Var.setGravity(17);
        t8Var.setTypeface(gl.o());
        addView(t8Var, rxe.t(165, -2, 17, 0, 17, 0, 12));
        o51 o51Var = new o51(vsbVar, context, false);
        this.e = o51Var;
        o51Var.setMinWidth(gl.M(200.0f));
        addView(o51Var, rxe.r(-2, 44, 17));
    }

    public or0(Context context, vsb vsbVar, qb9 qb9Var) {
        super(context);
        this.d = new Paint(1);
        this.e = new lm(this);
        this.b = vsbVar;
        this.c = qb9Var;
    }
}
