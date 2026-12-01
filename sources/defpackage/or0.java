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

    public or0(int i, ysb ysbVar, Context context) {
        super(context);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        s3b s3bVar = new s3b(context, 70, 0);
        frameLayout.addView(s3bVar, uxe.c(-1.0f, -1));
        hv4 hv4Var = new hv4(context, 1, 2);
        this.c = hv4Var;
        xu4 xu4Var = hv4Var.b;
        xu4Var.z = ctb.Wk;
        xu4Var.A = ctb.Xk;
        xu4Var.b();
        hv4Var.setStarParticlesView(s3bVar);
        frameLayout.addView(hv4Var, uxe.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        hv4Var.setPaused(false);
        a4b a4bVar = new a4b(i, ysbVar, context);
        this.d = a4bVar;
        f4f.a(a4bVar);
        a4bVar.setOnClickListener(new mxa(this, (byte) 5));
        frameLayout.addView(a4bVar, uxe.d(-2, -2.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, uxe.c(150.0f, -1));
        TextView textView = new TextView(context);
        this.b = textView;
        et2.s(textView, 1, 20.0f);
        int i2 = ctb.j5;
        aub.X(textView, i2, ysbVar);
        textView.setGravity(17);
        addView(textView, uxe.t(-2, -2, 1, 0, 2, 0, 0));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        aub.X(textView2, i2, ysbVar);
        textView2.setGravity(17);
        addView(textView2, uxe.t(-2, -2, 1, 0, 9, 0, 18));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 2:
                lm lmVar = (lm) this.e;
                super.dispatchDraw(canvas);
                Paint paint = (Paint) this.d;
                paint.setColor(ctb.v0(ctb.a7, (ysb) this.b));
                tb9 tb9Var = (tb9) this.c;
                float f = 1.0f;
                if (tb9Var != null) {
                    if (!tb9Var.canScrollVertically(1)) {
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
        addView(frameLayout, uxe.r(-1, -2, 1));
        frameLayout.setClipChildren(false);
        setClipChildren(false);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 22.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(1);
        addView(textView, uxe.q(-2, -2, 0.0f, 1, 16, 20, 16, 0));
        t96 t96Var = new t96(context, null);
        this.c = t96Var;
        t96Var.setTextSize(1, 14.0f);
        t96Var.setLineSpacing(gl.M(2.0f), 1.0f);
        t96Var.setGravity(1);
        addView(t96Var, uxe.q(-1, -2, 0.0f, 1, 24, 7, 24, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e = frameLayout2;
        addView(frameLayout2, uxe.r(-1, -2, 1));
        frameLayout2.setClipChildren(false);
    }

    public or0(Context context, ysb ysbVar) {
        super(context);
        setPadding(gl.M(24.0f), gl.M(21.0f), gl.M(24.0f), gl.M(21.0f));
        setOrientation(1);
        TextView textView = new TextView(context);
        this.b = textView;
        int i = ctb.y6;
        aub.X(textView, i, ysbVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setTextAlignment(4);
        addView(textView, uxe.k(0.0f, 0.0f, 0.0f, 19.0f, -1, -2));
        tb tbVar = new tb(context, true, ysbVar, (byte) 2);
        this.c = tbVar;
        tbVar.setMinWidth(gl.M(200.0f));
        tbVar.i(ve6.M0(2131746436, null), false, true);
        addView(tbVar, uxe.r(-2, 44, 17));
        t8 t8Var = new t8(context, ysbVar);
        this.d = t8Var;
        aub.X(t8Var, i, ysbVar);
        t8Var.setText(ve6.M0(2131746422, null));
        t8Var.setTextSize(1, 14.0f);
        t8Var.setTextAlignment(4);
        t8Var.setGravity(17);
        t8Var.setTypeface(gl.o());
        addView(t8Var, uxe.t(165, -2, 17, 0, 17, 0, 12));
        o51 o51Var = new o51(ysbVar, context, false);
        this.e = o51Var;
        o51Var.setMinWidth(gl.M(200.0f));
        addView(o51Var, uxe.r(-2, 44, 17));
    }

    public or0(Context context, ysb ysbVar, tb9 tb9Var) {
        super(context);
        this.d = new Paint(1);
        this.e = new lm(this);
        this.b = ysbVar;
        this.c = tb9Var;
    }
}
