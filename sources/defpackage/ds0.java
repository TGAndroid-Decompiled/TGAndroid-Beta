package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class ds0 extends LinearLayout {
    public final byte a = 3;
    public final Object b;
    public final View c;
    public final Object d;
    public final Object e;

    public ds0(int i, wqb wqbVar, Context context) {
        super(context);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        o1b o1bVar = new o1b(context, 70, 0);
        frameLayout.addView(o1bVar, dve.c(-1.0f, -1));
        ku4 ku4Var = new ku4(context, 1, 2);
        this.c = ku4Var;
        au4 au4Var = ku4Var.b;
        au4Var.z = brb.Wk;
        au4Var.A = brb.Xk;
        au4Var.b();
        ku4Var.setStarParticlesView(o1bVar);
        frameLayout.addView(ku4Var, dve.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        ku4Var.setPaused(false);
        w1b w1bVar = new w1b(i, wqbVar, context);
        this.d = w1bVar;
        s1f.a(w1bVar);
        w1bVar.setOnClickListener(new ama(this, (byte) 8));
        frameLayout.addView(w1bVar, dve.d(-2, -2.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, dve.c(150.0f, -1));
        TextView textView = new TextView(context);
        this.b = textView;
        ht2.t(textView, 1, 20.0f);
        int i2 = brb.j5;
        asb.X(textView, i2, wqbVar);
        textView.setGravity(17);
        addView(textView, dve.t(-2, -2, 1, 0, 2, 0, 0));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        asb.X(textView2, i2, wqbVar);
        textView2.setGravity(17);
        addView(textView2, dve.t(-2, -2, 1, 0, 9, 0, 18));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 2:
                mn mnVar = (mn) this.e;
                super.dispatchDraw(canvas);
                Paint paint = (Paint) this.d;
                paint.setColor(brb.v0(brb.a7, (wqb) this.b));
                u99 u99Var = (u99) this.c;
                float f = 1.0f;
                if (u99Var != null) {
                    if (!u99Var.canScrollVertically(1)) {
                        f = 0.0f;
                    }
                    paint.setAlpha((int) (mnVar.e(false, f) * 255.0f));
                } else {
                    paint.setAlpha((int) (mnVar.e(false, 1.0f) * 255.0f));
                }
                canvas.drawRect(0.0f, 0.0f, getWidth(), hm.e1(), paint);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    public ds0(Context context) {
        super(context);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        addView(frameLayout, dve.r(-1, -2, 1));
        frameLayout.setClipChildren(false);
        setClipChildren(false);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 22.0f);
        textView.setTypeface(hm.o());
        textView.setGravity(1);
        addView(textView, dve.q(-2, -2, 0.0f, 1, 16, 20, 16, 0));
        n86 n86Var = new n86(context, null);
        this.c = n86Var;
        n86Var.setTextSize(1, 14.0f);
        n86Var.setLineSpacing(hm.L(2.0f), 1.0f);
        n86Var.setGravity(1);
        addView(n86Var, dve.q(-1, -2, 0.0f, 1, 24, 7, 24, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e = frameLayout2;
        addView(frameLayout2, dve.r(-1, -2, 1));
        frameLayout2.setClipChildren(false);
    }

    public ds0(Context context, wqb wqbVar) {
        super(context);
        setPadding(hm.L(24.0f), hm.L(21.0f), hm.L(24.0f), hm.L(21.0f));
        setOrientation(1);
        TextView textView = new TextView(context);
        this.b = textView;
        int i = brb.y6;
        asb.X(textView, i, wqbVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setTextAlignment(4);
        addView(textView, dve.k(0.0f, 0.0f, 0.0f, 19.0f, -1, -2));
        ub ubVar = new ub(context, true, wqbVar, (byte) 2);
        this.c = ubVar;
        ubVar.setMinWidth(hm.L(200.0f));
        ubVar.i(nd6.M0(2131746412, null), false, true);
        addView(ubVar, dve.r(-2, 44, 17));
        t8 t8Var = new t8(context, wqbVar);
        this.d = t8Var;
        asb.X(t8Var, i, wqbVar);
        t8Var.setText(nd6.M0(2131746398, null));
        t8Var.setTextSize(1, 14.0f);
        t8Var.setTextAlignment(4);
        t8Var.setGravity(17);
        t8Var.setTypeface(hm.o());
        addView(t8Var, dve.t(165, -2, 17, 0, 17, 0, 12));
        c61 c61Var = new c61(wqbVar, context, false);
        this.e = c61Var;
        c61Var.setMinWidth(hm.L(200.0f));
        addView(c61Var, dve.r(-2, 44, 17));
    }

    public ds0(Context context, wqb wqbVar, u99 u99Var) {
        super(context);
        this.d = new Paint(1);
        this.e = new mn(this);
        this.b = wqbVar;
        this.c = u99Var;
    }
}
