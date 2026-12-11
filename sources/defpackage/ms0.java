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

    public ms0(int i, ewb ewbVar, Context context) {
        super(context);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        z6b z6bVar = new z6b(context, 70, 0);
        frameLayout.addView(z6bVar, b1f.c(-1.0f, -1));
        rw4 rw4Var = new rw4(context, 1, 2);
        this.c = rw4Var;
        hw4 hw4Var = rw4Var.b;
        hw4Var.z = jwb.Uk;
        hw4Var.A = jwb.Vk;
        hw4Var.b();
        rw4Var.setStarParticlesView(z6bVar);
        frameLayout.addView(rw4Var, b1f.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        rw4Var.setPaused(false);
        h7b h7bVar = new h7b(i, ewbVar, context);
        this.d = h7bVar;
        n7f.a(h7bVar);
        h7bVar.setOnClickListener(new opa(this, (byte) 11));
        frameLayout.addView(h7bVar, b1f.d(-2, -2.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, b1f.c(150.0f, -1));
        TextView textView = new TextView(context);
        this.b = textView;
        ku2.s(textView, 1, 20.0f);
        int i2 = jwb.j5;
        hxb.X(textView, i2, ewbVar);
        textView.setGravity(17);
        addView(textView, b1f.t(-2, -2, 1, 0, 2, 0, 0));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        hxb.X(textView2, i2, ewbVar);
        textView2.setGravity(17);
        addView(textView2, b1f.t(-2, -2, 1, 0, 9, 0, 18));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 2:
                fn fnVar = (fn) this.e;
                super.dispatchDraw(canvas);
                Paint paint = (Paint) this.d;
                paint.setColor(jwb.w0(jwb.a7, (ewb) this.b));
                ye9 ye9Var = (ye9) this.c;
                float f = 1.0f;
                if (ye9Var != null) {
                    if (!ye9Var.canScrollVertically(1)) {
                        f = 0.0f;
                    }
                    paint.setAlpha((int) (fnVar.e(false, f) * 255.0f));
                } else {
                    paint.setAlpha((int) (fnVar.e(false, 1.0f) * 255.0f));
                }
                canvas.drawRect(0.0f, 0.0f, getWidth(), am.h1(), paint);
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
        addView(frameLayout, b1f.r(-1, -2, 1));
        frameLayout.setClipChildren(false);
        setClipChildren(false);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 22.0f);
        textView.setTypeface(am.o());
        textView.setGravity(1);
        addView(textView, b1f.q(-2, -2, 0.0f, 1, 16, 20, 16, 0));
        hc6 hc6Var = new hc6(context, null);
        this.c = hc6Var;
        hc6Var.setTextSize(1, 14.0f);
        hc6Var.setLineSpacing(am.M(2.0f), 1.0f);
        hc6Var.setGravity(1);
        addView(hc6Var, b1f.q(-1, -2, 0.0f, 1, 24, 7, 24, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e = frameLayout2;
        addView(frameLayout2, b1f.r(-1, -2, 1));
        frameLayout2.setClipChildren(false);
    }

    public ms0(Context context, ewb ewbVar) {
        super(context);
        setPadding(am.M(24.0f), am.M(21.0f), am.M(24.0f), am.M(21.0f));
        setOrientation(1);
        TextView textView = new TextView(context);
        this.b = textView;
        int i = jwb.y6;
        hxb.X(textView, i, ewbVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setTextAlignment(4);
        addView(textView, b1f.k(0.0f, 0.0f, 0.0f, 19.0f, -1, -2));
        wb wbVar = new wb(context, true, ewbVar, (byte) 2);
        this.c = wbVar;
        wbVar.setMinWidth(am.M(200.0f));
        wbVar.i(jh6.M0(2131746375, null), false, true);
        addView(wbVar, b1f.r(-2, 44, 17));
        v8 v8Var = new v8(context, ewbVar);
        this.d = v8Var;
        hxb.X(v8Var, i, ewbVar);
        v8Var.setText(jh6.M0(2131746361, null));
        v8Var.setTextSize(1, 14.0f);
        v8Var.setTextAlignment(4);
        v8Var.setGravity(17);
        v8Var.setTypeface(am.o());
        addView(v8Var, b1f.t(165, -2, 17, 0, 17, 0, 12));
        l61 l61Var = new l61(ewbVar, context, false);
        this.e = l61Var;
        l61Var.setMinWidth(am.M(200.0f));
        addView(l61Var, b1f.r(-2, 44, 17));
    }

    public ms0(Context context, ewb ewbVar, ye9 ye9Var) {
        super(context);
        this.d = new Paint(1);
        this.e = new fn(this);
        this.b = ewbVar;
        this.c = ye9Var;
    }
}
