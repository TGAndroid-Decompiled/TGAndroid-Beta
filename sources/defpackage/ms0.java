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

    public ms0(int i, ayb aybVar, Context context) {
        super(context);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        p8b p8bVar = new p8b(context, 70, 0);
        frameLayout.addView(p8bVar, j3f.c(-1.0f, -1));
        hx4 hx4Var = new hx4(context, 1, 2);
        this.c = hx4Var;
        xw4 xw4Var = hx4Var.b;
        xw4Var.z = eyb.Ok;
        xw4Var.A = eyb.Pk;
        xw4Var.b();
        hx4Var.setStarParticlesView(p8bVar);
        frameLayout.addView(hx4Var, j3f.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        hx4Var.setPaused(false);
        x8b x8bVar = new x8b(i, aybVar, context);
        this.d = x8bVar;
        t9f.a(x8bVar);
        x8bVar.setOnClickListener(new nra(this, (byte) 10));
        frameLayout.addView(x8bVar, j3f.d(-2, -2.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, j3f.c(150.0f, -1));
        TextView textView = new TextView(context);
        this.b = textView;
        zu2.r(textView, 1, 20.0f);
        int i2 = eyb.d5;
        gzb.X(textView, i2, aybVar);
        textView.setGravity(17);
        addView(textView, j3f.t(-2, -2, 1, 0, 2, 0, 0));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        gzb.X(textView2, i2, aybVar);
        textView2.setGravity(17);
        addView(textView2, j3f.t(-2, -2, 1, 0, 9, 0, 18));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 2:
                gn gnVar = (gn) this.e;
                super.dispatchDraw(canvas);
                Paint paint = (Paint) this.d;
                paint.setColor(eyb.u0(eyb.U6, (ayb) this.b));
                eg9 eg9Var = (eg9) this.c;
                float f = 1.0f;
                if (eg9Var != null) {
                    if (!eg9Var.canScrollVertically(1)) {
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
        addView(frameLayout, j3f.r(-1, -2, 1));
        frameLayout.setClipChildren(false);
        setClipChildren(false);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 22.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(1);
        addView(textView, j3f.q(-2, -2, 0.0f, 1, 16, 20, 16, 0));
        gd6 gd6Var = new gd6(context, null);
        this.c = gd6Var;
        gd6Var.setTextSize(1, 14.0f);
        gd6Var.setLineSpacing(bm.M(2.0f), 1.0f);
        gd6Var.setGravity(1);
        addView(gd6Var, j3f.q(-1, -2, 0.0f, 1, 24, 7, 24, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e = frameLayout2;
        addView(frameLayout2, j3f.r(-1, -2, 1));
        frameLayout2.setClipChildren(false);
    }

    public ms0(Context context, ayb aybVar) {
        super(context);
        setPadding(bm.M(24.0f), bm.M(21.0f), bm.M(24.0f), bm.M(21.0f));
        setOrientation(1);
        TextView textView = new TextView(context);
        this.b = textView;
        int i = eyb.s6;
        gzb.X(textView, i, aybVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setTextAlignment(4);
        addView(textView, j3f.k(0.0f, 0.0f, 0.0f, 19.0f, -1, -2));
        xb xbVar = new xb(context, true, aybVar, (byte) 2);
        this.c = xbVar;
        xbVar.setMinWidth(bm.M(200.0f));
        xbVar.i(ii6.M0(2131746359, null), false, true);
        addView(xbVar, j3f.r(-2, 44, 17));
        w8 w8Var = new w8(context, aybVar);
        this.d = w8Var;
        gzb.X(w8Var, i, aybVar);
        w8Var.setText(ii6.M0(2131746345, null));
        w8Var.setTextSize(1, 14.0f);
        w8Var.setTextAlignment(4);
        w8Var.setGravity(17);
        w8Var.setTypeface(bm.o());
        addView(w8Var, j3f.t(165, -2, 17, 0, 17, 0, 12));
        o61 o61Var = new o61(aybVar, context, false);
        this.e = o61Var;
        o61Var.setMinWidth(bm.M(200.0f));
        addView(o61Var, j3f.r(-2, 44, 17));
    }

    public ms0(Context context, ayb aybVar, eg9 eg9Var) {
        super(context);
        this.d = new Paint(1);
        this.e = new gn(this);
        this.b = aybVar;
        this.c = eg9Var;
    }
}
