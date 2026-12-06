package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class gs0 extends LinearLayout {
    public final byte a = 3;
    public final Object b;
    public final View c;
    public final Object d;
    public final Object e;

    public gs0(int i, nvb nvbVar, Context context) {
        super(context);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        h6b h6bVar = new h6b(context, 70, 0);
        frameLayout.addView(h6bVar, n0f.c(-1.0f, -1));
        ow4 ow4Var = new ow4(context, 1, 2);
        this.c = ow4Var;
        ew4 ew4Var = ow4Var.b;
        ew4Var.z = svb.Uk;
        ew4Var.A = svb.Vk;
        ew4Var.b();
        ow4Var.setStarParticlesView(h6bVar);
        frameLayout.addView(ow4Var, n0f.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        ow4Var.setPaused(false);
        p6b p6bVar = new p6b(i, nvbVar, context);
        this.d = p6bVar;
        b7f.a(p6bVar);
        p6bVar.setOnClickListener(new mya(this, (byte) 6));
        frameLayout.addView(p6bVar, n0f.d(-2, -2.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, n0f.c(150.0f, -1));
        TextView textView = new TextView(context);
        this.b = textView;
        gu2.s(textView, 1, 20.0f);
        int i2 = svb.j5;
        qwb.X(textView, i2, nvbVar);
        textView.setGravity(17);
        addView(textView, n0f.t(-2, -2, 1, 0, 2, 0, 0));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        qwb.X(textView2, i2, nvbVar);
        textView2.setGravity(17);
        addView(textView2, n0f.t(-2, -2, 1, 0, 9, 0, 18));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 2:
                zm zmVar = (zm) this.e;
                super.dispatchDraw(canvas);
                Paint paint = (Paint) this.d;
                paint.setColor(svb.w0(svb.a7, (nvb) this.b));
                ce9 ce9Var = (ce9) this.c;
                float f = 1.0f;
                if (ce9Var != null) {
                    if (!ce9Var.canScrollVertically(1)) {
                        f = 0.0f;
                    }
                    paint.setAlpha((int) (zmVar.e(false, f) * 255.0f));
                } else {
                    paint.setAlpha((int) (zmVar.e(false, 1.0f) * 255.0f));
                }
                canvas.drawRect(0.0f, 0.0f, getWidth(), ul.g1(), paint);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    public gs0(Context context) {
        super(context);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        addView(frameLayout, n0f.r(-1, -2, 1));
        frameLayout.setClipChildren(false);
        setClipChildren(false);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 22.0f);
        textView.setTypeface(ul.o());
        textView.setGravity(1);
        addView(textView, n0f.q(-2, -2, 0.0f, 1, 16, 20, 16, 0));
        db6 db6Var = new db6(context, null);
        this.c = db6Var;
        db6Var.setTextSize(1, 14.0f);
        db6Var.setLineSpacing(ul.M(2.0f), 1.0f);
        db6Var.setGravity(1);
        addView(db6Var, n0f.q(-1, -2, 0.0f, 1, 24, 7, 24, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e = frameLayout2;
        addView(frameLayout2, n0f.r(-1, -2, 1));
        frameLayout2.setClipChildren(false);
    }

    public gs0(Context context, nvb nvbVar) {
        super(context);
        setPadding(ul.M(24.0f), ul.M(21.0f), ul.M(24.0f), ul.M(21.0f));
        setOrientation(1);
        TextView textView = new TextView(context);
        this.b = textView;
        int i = svb.y6;
        qwb.X(textView, i, nvbVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setTextAlignment(4);
        addView(textView, n0f.k(0.0f, 0.0f, 0.0f, 19.0f, -1, -2));
        wb wbVar = new wb(context, true, nvbVar, (byte) 2);
        this.c = wbVar;
        wbVar.setMinWidth(ul.M(200.0f));
        wbVar.i(fg6.M0(2131746392, null), false, true);
        addView(wbVar, n0f.r(-2, 44, 17));
        v8 v8Var = new v8(context, nvbVar);
        this.d = v8Var;
        qwb.X(v8Var, i, nvbVar);
        v8Var.setText(fg6.M0(2131746378, null));
        v8Var.setTextSize(1, 14.0f);
        v8Var.setTextAlignment(4);
        v8Var.setGravity(17);
        v8Var.setTypeface(ul.o());
        addView(v8Var, n0f.t(165, -2, 17, 0, 17, 0, 12));
        g61 g61Var = new g61(nvbVar, context, false);
        this.e = g61Var;
        g61Var.setMinWidth(ul.M(200.0f));
        addView(g61Var, n0f.r(-2, 44, 17));
    }

    public gs0(Context context, nvb nvbVar, ce9 ce9Var) {
        super(context);
        this.d = new Paint(1);
        this.e = new zm(this);
        this.b = nvbVar;
        this.c = ce9Var;
    }
}
