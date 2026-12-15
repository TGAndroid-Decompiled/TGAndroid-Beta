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

    public ms0(int i, yxb yxbVar, Context context) {
        super(context);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        o8b o8bVar = new o8b(context, 70, 0);
        frameLayout.addView(o8bVar, h3f.c(-1.0f, -1));
        gx4 gx4Var = new gx4(context, 1, 2);
        this.c = gx4Var;
        ww4 ww4Var = gx4Var.b;
        ww4Var.z = cyb.Ok;
        ww4Var.A = cyb.Pk;
        ww4Var.b();
        gx4Var.setStarParticlesView(o8bVar);
        frameLayout.addView(gx4Var, h3f.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        gx4Var.setPaused(false);
        w8b w8bVar = new w8b(i, yxbVar, context);
        this.d = w8bVar;
        r9f.a(w8bVar);
        w8bVar.setOnClickListener(new mra(this, (byte) 10));
        frameLayout.addView(w8bVar, h3f.d(-2, -2.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, h3f.c(150.0f, -1));
        TextView textView = new TextView(context);
        this.b = textView;
        zu2.r(textView, 1, 20.0f);
        int i2 = cyb.d5;
        ezb.X(textView, i2, yxbVar);
        textView.setGravity(17);
        addView(textView, h3f.t(-2, -2, 1, 0, 2, 0, 0));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        ezb.X(textView2, i2, yxbVar);
        textView2.setGravity(17);
        addView(textView2, h3f.t(-2, -2, 1, 0, 9, 0, 18));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 2:
                gn gnVar = (gn) this.e;
                super.dispatchDraw(canvas);
                Paint paint = (Paint) this.d;
                paint.setColor(cyb.u0(cyb.U6, (yxb) this.b));
                dg9 dg9Var = (dg9) this.c;
                float f = 1.0f;
                if (dg9Var != null) {
                    if (!dg9Var.canScrollVertically(1)) {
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
        addView(frameLayout, h3f.r(-1, -2, 1));
        frameLayout.setClipChildren(false);
        setClipChildren(false);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 22.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(1);
        addView(textView, h3f.q(-2, -2, 0.0f, 1, 16, 20, 16, 0));
        fd6 fd6Var = new fd6(context, null);
        this.c = fd6Var;
        fd6Var.setTextSize(1, 14.0f);
        fd6Var.setLineSpacing(bm.M(2.0f), 1.0f);
        fd6Var.setGravity(1);
        addView(fd6Var, h3f.q(-1, -2, 0.0f, 1, 24, 7, 24, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e = frameLayout2;
        addView(frameLayout2, h3f.r(-1, -2, 1));
        frameLayout2.setClipChildren(false);
    }

    public ms0(Context context, yxb yxbVar) {
        super(context);
        setPadding(bm.M(24.0f), bm.M(21.0f), bm.M(24.0f), bm.M(21.0f));
        setOrientation(1);
        TextView textView = new TextView(context);
        this.b = textView;
        int i = cyb.s6;
        ezb.X(textView, i, yxbVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setTextAlignment(4);
        addView(textView, h3f.k(0.0f, 0.0f, 0.0f, 19.0f, -1, -2));
        xb xbVar = new xb(context, true, yxbVar, (byte) 2);
        this.c = xbVar;
        xbVar.setMinWidth(bm.M(200.0f));
        xbVar.i(hi6.M0(2131746359, null), false, true);
        addView(xbVar, h3f.r(-2, 44, 17));
        w8 w8Var = new w8(context, yxbVar);
        this.d = w8Var;
        ezb.X(w8Var, i, yxbVar);
        w8Var.setText(hi6.M0(2131746345, null));
        w8Var.setTextSize(1, 14.0f);
        w8Var.setTextAlignment(4);
        w8Var.setGravity(17);
        w8Var.setTypeface(bm.o());
        addView(w8Var, h3f.t(165, -2, 17, 0, 17, 0, 12));
        o61 o61Var = new o61(yxbVar, context, false);
        this.e = o61Var;
        o61Var.setMinWidth(bm.M(200.0f));
        addView(o61Var, h3f.r(-2, 44, 17));
    }

    public ms0(Context context, yxb yxbVar, dg9 dg9Var) {
        super(context);
        this.d = new Paint(1);
        this.e = new gn(this);
        this.b = yxbVar;
        this.c = dg9Var;
    }
}
