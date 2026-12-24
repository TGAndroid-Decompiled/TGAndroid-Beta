package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class is0 extends LinearLayout {
    public final byte a = 3;
    public final Object b;
    public final View c;
    public final Object d;
    public final Object e;

    public is0(int i, k0c k0cVar, Context context) {
        super(context);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        lab labVar = new lab(context, 70, 0);
        frameLayout.addView(labVar, o6f.c(-1.0f, -1));
        ox4 ox4Var = new ox4(context, 1, 2);
        this.c = ox4Var;
        ex4 ex4Var = ox4Var.b;
        ex4Var.z = p0c.Ok;
        ex4Var.A = p0c.Pk;
        ex4Var.b();
        ox4Var.setStarParticlesView(labVar);
        frameLayout.addView(ox4Var, o6f.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        ox4Var.setPaused(false);
        tab tabVar = new tab(i, k0cVar, context);
        this.d = tabVar;
        cdf.a(tabVar);
        tabVar.setOnClickListener(new wsa(this, (byte) 12));
        frameLayout.addView(tabVar, o6f.d(-2, -2.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, o6f.c(150.0f, -1));
        TextView textView = new TextView(context);
        this.b = textView;
        xu2.r(textView, 1, 20.0f);
        int i2 = p0c.d5;
        r1c.X(textView, i2, k0cVar);
        textView.setGravity(17);
        addView(textView, o6f.t(-2, -2, 1, 0, 2, 0, 0));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        r1c.X(textView2, i2, k0cVar);
        textView2.setGravity(17);
        addView(textView2, o6f.t(-2, -2, 1, 0, 9, 0, 18));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 2:
                gn gnVar = (gn) this.e;
                super.dispatchDraw(canvas);
                Paint paint = (Paint) this.d;
                paint.setColor(p0c.u0(p0c.U6, (k0c) this.b));
                bi9 bi9Var = (bi9) this.c;
                float f = 1.0f;
                if (bi9Var != null) {
                    if (!bi9Var.canScrollVertically(1)) {
                        f = 0.0f;
                    }
                    paint.setAlpha((int) (gnVar.f(false, f) * 255.0f));
                } else {
                    paint.setAlpha((int) (gnVar.f(false, 1.0f) * 255.0f));
                }
                canvas.drawRect(0.0f, 0.0f, getWidth(), bm.i1(), paint);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    public is0(Context context) {
        super(context);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        addView(frameLayout, o6f.r(-1, -2, 1));
        frameLayout.setClipChildren(false);
        setClipChildren(false);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 22.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(1);
        addView(textView, o6f.q(-2, -2, 0.0f, 1, 16, 20, 16, 0));
        ud6 ud6Var = new ud6(context, null);
        this.c = ud6Var;
        ud6Var.setTextSize(1, 14.0f);
        ud6Var.setLineSpacing(bm.M(2.0f), 1.0f);
        ud6Var.setGravity(1);
        addView(ud6Var, o6f.q(-1, -2, 0.0f, 1, 24, 7, 24, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e = frameLayout2;
        addView(frameLayout2, o6f.r(-1, -2, 1));
        frameLayout2.setClipChildren(false);
    }

    public is0(Context context, k0c k0cVar) {
        super(context);
        setPadding(bm.M(24.0f), bm.M(21.0f), bm.M(24.0f), bm.M(21.0f));
        setOrientation(1);
        TextView textView = new TextView(context);
        this.b = textView;
        int i = p0c.s6;
        r1c.X(textView, i, k0cVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setTextAlignment(4);
        addView(textView, o6f.k(0.0f, 0.0f, 0.0f, 19.0f, -1, -2));
        xb xbVar = new xb(context, true, k0cVar, (byte) 2);
        this.c = xbVar;
        xbVar.setMinWidth(bm.M(200.0f));
        xbVar.i(wi6.M0(2131746309, null), false, true);
        addView(xbVar, o6f.r(-2, 44, 17));
        w8 w8Var = new w8(context, k0cVar);
        this.d = w8Var;
        r1c.X(w8Var, i, k0cVar);
        w8Var.setText(wi6.M0(2131746295, null));
        w8Var.setTextSize(1, 14.0f);
        w8Var.setTextAlignment(4);
        w8Var.setGravity(17);
        w8Var.setTypeface(bm.o());
        addView(w8Var, o6f.t(165, -2, 17, 0, 17, 0, 12));
        l61 l61Var = new l61(k0cVar, context, false);
        this.e = l61Var;
        l61Var.setMinWidth(bm.M(200.0f));
        addView(l61Var, o6f.r(-2, 44, 17));
    }

    public is0(Context context, k0c k0cVar, bi9 bi9Var) {
        super(context);
        this.d = new Paint(1);
        this.e = new gn(this);
        this.b = k0cVar;
        this.c = bi9Var;
    }
}
