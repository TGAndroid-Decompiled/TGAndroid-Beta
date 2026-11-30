package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class dr0 extends LinearLayout {
    public final byte a = 3;
    public final Object b;
    public final View c;
    public final Object d;
    public final Object e;

    public dr0(int i, kqb kqbVar, Context context) {
        super(context);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        i1b i1bVar = new i1b(context, 70, 0);
        frameLayout.addView(i1bVar, que.c(-1.0f, -1));
        fu4 fu4Var = new fu4(context, 1, 2);
        this.c = fu4Var;
        vt4 vt4Var = fu4Var.b;
        vt4Var.z = pqb.Wk;
        vt4Var.A = pqb.Xk;
        vt4Var.b();
        fu4Var.setStarParticlesView(i1bVar);
        frameLayout.addView(fu4Var, que.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        fu4Var.setPaused(false);
        q1b q1bVar = new q1b(i, kqbVar, context);
        this.d = q1bVar;
        g1f.a(q1bVar);
        q1bVar.setOnClickListener(new ava(this, (byte) 5));
        frameLayout.addView(q1bVar, que.d(-2, -2.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, que.c(150.0f, -1));
        TextView textView = new TextView(context);
        this.b = textView;
        ks2.t(textView, 1, 20.0f);
        int i2 = pqb.j5;
        nrb.X(textView, i2, kqbVar);
        textView.setGravity(17);
        addView(textView, que.t(-2, -2, 1, 0, 2, 0, 0));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        nrb.X(textView2, i2, kqbVar);
        textView2.setGravity(17);
        addView(textView2, que.t(-2, -2, 1, 0, 9, 0, 18));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 2:
                lm lmVar = (lm) this.e;
                super.dispatchDraw(canvas);
                Paint paint = (Paint) this.d;
                paint.setColor(pqb.v0(pqb.a7, (kqb) this.b));
                l99 l99Var = (l99) this.c;
                float f = 1.0f;
                if (l99Var != null) {
                    if (!l99Var.canScrollVertically(1)) {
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

    public dr0(Context context) {
        super(context);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        addView(frameLayout, que.r(-1, -2, 1));
        frameLayout.setClipChildren(false);
        setClipChildren(false);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 22.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(1);
        addView(textView, que.q(-2, -2, 0.0f, 1, 16, 20, 16, 0));
        s76 s76Var = new s76(context, null);
        this.c = s76Var;
        s76Var.setTextSize(1, 14.0f);
        s76Var.setLineSpacing(gl.M(2.0f), 1.0f);
        s76Var.setGravity(1);
        addView(s76Var, que.q(-1, -2, 0.0f, 1, 24, 7, 24, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e = frameLayout2;
        addView(frameLayout2, que.r(-1, -2, 1));
        frameLayout2.setClipChildren(false);
    }

    public dr0(Context context, kqb kqbVar) {
        super(context);
        setPadding(gl.M(24.0f), gl.M(21.0f), gl.M(24.0f), gl.M(21.0f));
        setOrientation(1);
        TextView textView = new TextView(context);
        this.b = textView;
        int i = pqb.y6;
        nrb.X(textView, i, kqbVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setTextAlignment(4);
        addView(textView, que.k(0.0f, 0.0f, 0.0f, 19.0f, -1, -2));
        tb tbVar = new tb(context, true, kqbVar, (byte) 2);
        this.c = tbVar;
        tbVar.setMinWidth(gl.M(200.0f));
        tbVar.i(sc6.M0(2131746436, null), false, true);
        addView(tbVar, que.r(-2, 44, 17));
        t8 t8Var = new t8(context, kqbVar);
        this.d = t8Var;
        nrb.X(t8Var, i, kqbVar);
        t8Var.setText(sc6.M0(2131746422, null));
        t8Var.setTextSize(1, 14.0f);
        t8Var.setTextAlignment(4);
        t8Var.setGravity(17);
        t8Var.setTypeface(gl.o());
        addView(t8Var, que.t(165, -2, 17, 0, 17, 0, 12));
        d51 d51Var = new d51(kqbVar, context, false);
        this.e = d51Var;
        d51Var.setMinWidth(gl.M(200.0f));
        addView(d51Var, que.r(-2, 44, 17));
    }

    public dr0(Context context, kqb kqbVar, l99 l99Var) {
        super(context);
        this.d = new Paint(1);
        this.e = new lm(this);
        this.b = kqbVar;
        this.c = l99Var;
    }
}
