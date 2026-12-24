package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class au0 extends LinearLayout {
    public final byte a = 3;
    public final Object b;
    public final View c;
    public final Object d;
    public final Object e;

    public au0(int i, h8c h8cVar, Context context) {
        super(context);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        iib iibVar = new iib(context, 70, 0);
        frameLayout.addView(iibVar, mgf.c(-1.0f, -1));
        q25 q25Var = new q25(context, 1, 2);
        this.c = q25Var;
        g25 g25Var = q25Var.b;
        g25Var.z = l8c.Ok;
        g25Var.A = l8c.Pk;
        g25Var.b();
        q25Var.setStarParticlesView(iibVar);
        frameLayout.addView(q25Var, mgf.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        q25Var.setPaused(false);
        rib ribVar = new rib(i, h8cVar, context);
        this.d = ribVar;
        anf.a(ribVar);
        ribVar.setOnClickListener(new rxa(this, (byte) 13));
        frameLayout.addView(ribVar, mgf.d(-2, -2.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, mgf.c(150.0f, -1));
        TextView textView = new TextView(context);
        this.b = textView;
        ax2.t(textView, 1, 20.0f);
        int i2 = l8c.d5;
        n9c.X(textView, i2, h8cVar);
        textView.setGravity(17);
        addView(textView, mgf.t(-2, -2, 1, 0, 2, 0, 0));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        n9c.X(textView2, i2, h8cVar);
        textView2.setGravity(17);
        addView(textView2, mgf.t(-2, -2, 1, 0, 9, 0, 18));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 2:
                io ioVar = (io) this.e;
                super.dispatchDraw(canvas);
                Paint paint = (Paint) this.d;
                paint.setColor(l8c.u0(l8c.U6, (h8c) this.b));
                uo9 uo9Var = (uo9) this.c;
                float f = 1.0f;
                if (uo9Var != null) {
                    if (!uo9Var.canScrollVertically(1)) {
                        f = 0.0f;
                    }
                    paint.setAlpha((int) (ioVar.f(false, f) * 255.0f));
                } else {
                    paint.setAlpha((int) (ioVar.f(false, 1.0f) * 255.0f));
                }
                canvas.drawRect(0.0f, 0.0f, getWidth(), cn.i1(), paint);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    public au0(Context context) {
        super(context);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        addView(frameLayout, mgf.r(-1, -2, 1));
        frameLayout.setClipChildren(false);
        setClipChildren(false);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 22.0f);
        textView.setTypeface(cn.o());
        textView.setGravity(1);
        addView(textView, mgf.q(-2, -2, 0.0f, 1, 16, 20, 16, 0));
        vj6 vj6Var = new vj6(context, null);
        this.c = vj6Var;
        vj6Var.setTextSize(1, 14.0f);
        vj6Var.setLineSpacing(cn.M(2.0f), 1.0f);
        vj6Var.setGravity(1);
        addView(vj6Var, mgf.q(-1, -2, 0.0f, 1, 24, 7, 24, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e = frameLayout2;
        addView(frameLayout2, mgf.r(-1, -2, 1));
        frameLayout2.setClipChildren(false);
    }

    public au0(Context context, h8c h8cVar) {
        super(context);
        setPadding(cn.M(24.0f), cn.M(21.0f), cn.M(24.0f), cn.M(21.0f));
        setOrientation(1);
        TextView textView = new TextView(context);
        this.b = textView;
        int i = l8c.s6;
        n9c.X(textView, i, h8cVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setTextAlignment(4);
        addView(textView, mgf.k(0.0f, 0.0f, 0.0f, 19.0f, -1, -2));
        xb xbVar = new xb(context, true, h8cVar, (byte) 2);
        this.c = xbVar;
        xbVar.setMinWidth(cn.M(200.0f));
        xbVar.i(xo6.M0(2131746278, null), false, true);
        addView(xbVar, mgf.r(-2, 44, 17));
        w8 w8Var = new w8(context, h8cVar);
        this.d = w8Var;
        n9c.X(w8Var, i, h8cVar);
        w8Var.setText(xo6.M0(2131746264, null));
        w8Var.setTextSize(1, 14.0f);
        w8Var.setTextAlignment(4);
        w8Var.setGravity(17);
        w8Var.setTypeface(cn.o());
        addView(w8Var, mgf.t(165, -2, 17, 0, 17, 0, 12));
        f81 f81Var = new f81(h8cVar, context, false);
        this.e = f81Var;
        f81Var.setMinWidth(cn.M(200.0f));
        addView(f81Var, mgf.r(-2, 44, 17));
    }

    public au0(Context context, h8c h8cVar, uo9 uo9Var) {
        super(context);
        this.d = new Paint(1);
        this.e = new io(this);
        this.b = h8cVar;
        this.c = uo9Var;
    }
}
