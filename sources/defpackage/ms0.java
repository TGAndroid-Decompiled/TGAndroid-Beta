package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class ms0 extends LinearLayout {
    public final byte a = 3;
    public final Object b;
    public final View c;
    public final Object d;
    public final Object e;

    public ms0(int i, cyb cybVar, Context context) {
        super(context);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        s8b s8bVar = new s8b(context, 70, 0);
        frameLayout.addView(s8bVar, l3f.c(-1.0f, -1));
        jx4 jx4Var = new jx4(context, 1, 2);
        this.c = jx4Var;
        zw4 zw4Var = jx4Var.b;
        zw4Var.z = gyb.Ok;
        zw4Var.A = gyb.Pk;
        zw4Var.b();
        jx4Var.setStarParticlesView(s8bVar);
        frameLayout.addView(jx4Var, l3f.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        jx4Var.setPaused(false);
        a9b a9bVar = new a9b(i, cybVar, context);
        this.d = a9bVar;
        v9f.a(a9bVar);
        a9bVar.setOnClickListener(new pra(this, (byte) 10));
        frameLayout.addView(a9bVar, l3f.d(-2, -2.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, l3f.c(150.0f, -1));
        TextView textView = new TextView(context);
        this.b = textView;
        zu2.r(textView, 1, 20.0f);
        int i2 = gyb.d5;
        izb.X(textView, i2, cybVar);
        textView.setGravity(17);
        addView(textView, l3f.t(-2, -2, 1, 0, 2, 0, 0));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        izb.X(textView2, i2, cybVar);
        textView2.setGravity(17);
        addView(textView2, l3f.t(-2, -2, 1, 0, 9, 0, 18));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 2:
                gn gnVar = (gn) this.e;
                super.dispatchDraw(canvas);
                Paint paint = (Paint) this.d;
                paint.setColor(gyb.u0(gyb.U6, (cyb) this.b));
                gg9 gg9Var = (gg9) this.c;
                float f = 1.0f;
                if (gg9Var != null) {
                    if (!gg9Var.canScrollVertically(1)) {
                        f = 0.0f;
                    }
                    paint.setAlpha((int) (gnVar.e(false, f) * 255.0f));
                } else {
                    paint.setAlpha((int) (gnVar.e(false, 1.0f) * 255.0f));
                }
                canvas.drawRect(0.0f, 0.0f, getWidth(), bm.h1(), paint);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    public ms0(Context context) {
        super(context);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        addView(frameLayout, l3f.r(-1, -2, 1));
        frameLayout.setClipChildren(false);
        setClipChildren(false);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 22.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(1);
        addView(textView, l3f.q(-2, -2, 0.0f, 1, 16, 20, 16, 0));
        id6 id6Var = new id6(context, null);
        this.c = id6Var;
        id6Var.setTextSize(1, 14.0f);
        id6Var.setLineSpacing(bm.M(2.0f), 1.0f);
        id6Var.setGravity(1);
        addView(id6Var, l3f.q(-1, -2, 0.0f, 1, 24, 7, 24, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e = frameLayout2;
        addView(frameLayout2, l3f.r(-1, -2, 1));
        frameLayout2.setClipChildren(false);
    }

    public ms0(Context context, cyb cybVar) {
        super(context);
        setPadding(bm.M(24.0f), bm.M(21.0f), bm.M(24.0f), bm.M(21.0f));
        setOrientation(1);
        TextView textView = new TextView(context);
        this.b = textView;
        int i = gyb.s6;
        izb.X(textView, i, cybVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setTextAlignment(4);
        addView(textView, l3f.k(0.0f, 0.0f, 0.0f, 19.0f, -1, -2));
        xb xbVar = new xb(context, true, cybVar, (byte) 2);
        this.c = xbVar;
        xbVar.setMinWidth(bm.M(200.0f));
        xbVar.i(ki6.M0(2131746359, null), false, true);
        addView(xbVar, l3f.r(-2, 44, 17));
        w8 w8Var = new w8(context, cybVar);
        this.d = w8Var;
        izb.X(w8Var, i, cybVar);
        w8Var.setText(ki6.M0(2131746345, null));
        w8Var.setTextSize(1, 14.0f);
        w8Var.setTextAlignment(4);
        w8Var.setGravity(17);
        w8Var.setTypeface(bm.o());
        addView(w8Var, l3f.t(165, -2, 17, 0, 17, 0, 12));
        o61 o61Var = new o61(cybVar, context, false);
        this.e = o61Var;
        o61Var.setMinWidth(bm.M(200.0f));
        addView(o61Var, l3f.r(-2, 44, 17));
    }

    public ms0(Context context, cyb cybVar, gg9 gg9Var) {
        super(context);
        this.d = new Paint(1);
        this.e = new gn(this);
        this.b = cybVar;
        this.c = gg9Var;
    }
}
