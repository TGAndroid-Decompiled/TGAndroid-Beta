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

    public dr0(int i, trb trbVar, Context context) {
        super(context);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        o2b o2bVar = new o2b(context, 70, 0);
        frameLayout.addView(o2bVar, rwe.c(-1.0f, -1));
        ku4 ku4Var = new ku4(context, 1, 2);
        this.c = ku4Var;
        au4 au4Var = ku4Var.b;
        au4Var.z = xrb.Wk;
        au4Var.A = xrb.Xk;
        au4Var.b();
        ku4Var.setStarParticlesView(o2bVar);
        frameLayout.addView(ku4Var, rwe.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        ku4Var.setPaused(false);
        w2b w2bVar = new w2b(i, trbVar, context);
        this.d = w2bVar;
        c3f.a(w2bVar);
        w2bVar.setOnClickListener(new iwa(this, (byte) 5));
        frameLayout.addView(w2bVar, rwe.d(-2, -2.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, rwe.c(150.0f, -1));
        TextView textView = new TextView(context);
        this.b = textView;
        ls2.s(textView, 1, 20.0f);
        int i2 = xrb.j5;
        vsb.X(textView, i2, trbVar);
        textView.setGravity(17);
        addView(textView, rwe.t(-2, -2, 1, 0, 2, 0, 0));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        vsb.X(textView2, i2, trbVar);
        textView2.setGravity(17);
        addView(textView2, rwe.t(-2, -2, 1, 0, 9, 0, 18));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 2:
                mm mmVar = (mm) this.e;
                super.dispatchDraw(canvas);
                Paint paint = (Paint) this.d;
                paint.setColor(xrb.v0(xrb.a7, (trb) this.b));
                ra9 ra9Var = (ra9) this.c;
                float f = 1.0f;
                if (ra9Var != null) {
                    if (!ra9Var.canScrollVertically(1)) {
                        f = 0.0f;
                    }
                    paint.setAlpha((int) (mmVar.e(false, f) * 255.0f));
                } else {
                    paint.setAlpha((int) (mmVar.e(false, 1.0f) * 255.0f));
                }
                canvas.drawRect(0.0f, 0.0f, getWidth(), hl.f1(), paint);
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
        addView(frameLayout, rwe.r(-1, -2, 1));
        frameLayout.setClipChildren(false);
        setClipChildren(false);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 22.0f);
        textView.setTypeface(hl.o());
        textView.setGravity(1);
        addView(textView, rwe.q(-2, -2, 0.0f, 1, 16, 20, 16, 0));
        v86 v86Var = new v86(context, null);
        this.c = v86Var;
        v86Var.setTextSize(1, 14.0f);
        v86Var.setLineSpacing(hl.M(2.0f), 1.0f);
        v86Var.setGravity(1);
        addView(v86Var, rwe.q(-1, -2, 0.0f, 1, 24, 7, 24, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e = frameLayout2;
        addView(frameLayout2, rwe.r(-1, -2, 1));
        frameLayout2.setClipChildren(false);
    }

    public dr0(Context context, trb trbVar) {
        super(context);
        setPadding(hl.M(24.0f), hl.M(21.0f), hl.M(24.0f), hl.M(21.0f));
        setOrientation(1);
        TextView textView = new TextView(context);
        this.b = textView;
        int i = xrb.y6;
        vsb.X(textView, i, trbVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setTextAlignment(4);
        addView(textView, rwe.k(0.0f, 0.0f, 0.0f, 19.0f, -1, -2));
        ub ubVar = new ub(context, true, trbVar, (byte) 2);
        this.c = ubVar;
        ubVar.setMinWidth(hl.M(200.0f));
        ubVar.i(xd6.M0(2131746436, null), false, true);
        addView(ubVar, rwe.r(-2, 44, 17));
        t8 t8Var = new t8(context, trbVar);
        this.d = t8Var;
        vsb.X(t8Var, i, trbVar);
        t8Var.setText(xd6.M0(2131746422, null));
        t8Var.setTextSize(1, 14.0f);
        t8Var.setTextAlignment(4);
        t8Var.setGravity(17);
        t8Var.setTypeface(hl.o());
        addView(t8Var, rwe.t(165, -2, 17, 0, 17, 0, 12));
        d51 d51Var = new d51(trbVar, context, false);
        this.e = d51Var;
        d51Var.setMinWidth(hl.M(200.0f));
        addView(d51Var, rwe.r(-2, 44, 17));
    }

    public dr0(Context context, trb trbVar, ra9 ra9Var) {
        super(context);
        this.d = new Paint(1);
        this.e = new mm(this);
        this.b = trbVar;
        this.c = ra9Var;
    }
}
