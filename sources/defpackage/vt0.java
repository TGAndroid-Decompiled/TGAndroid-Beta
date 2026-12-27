package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class vt0 extends LinearLayout {
    public final byte a = 3;
    public final Object b;
    public final View c;
    public final Object d;
    public final Object e;

    public vt0(int i, krd krdVar, Context context) {
        super(context);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        cib cibVar = new cib(context, 70, 0);
        frameLayout.addView(cibVar, tzg.c(-1.0f, -1));
        k25 k25Var = new k25(context, 1, 2);
        this.c = k25Var;
        a25 a25Var = k25Var.b;
        a25Var.z = ord.Ok;
        a25Var.A = ord.Pk;
        a25Var.b();
        k25Var.setStarParticlesView(cibVar);
        frameLayout.addView(k25Var, tzg.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        k25Var.setPaused(false);
        kib kibVar = new kib(i, krdVar, context);
        this.d = kibVar;
        m6h.a(kibVar);
        kibVar.setOnClickListener(new nta(this, (byte) 14));
        frameLayout.addView(kibVar, tzg.d(-2, -2.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, tzg.c(150.0f, -1));
        TextView textView = new TextView(context);
        this.b = textView;
        sw2.t(textView, 1, 20.0f);
        int i2 = ord.d5;
        qsd.X(textView, i2, krdVar);
        textView.setGravity(17);
        addView(textView, tzg.t(-2, -2, 1, 0, 2, 0, 0));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        qsd.X(textView2, i2, krdVar);
        textView2.setGravity(17);
        addView(textView2, tzg.t(-2, -2, 1, 0, 9, 0, 18));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 2:
                go goVar = (go) this.e;
                super.dispatchDraw(canvas);
                Paint paint = (Paint) this.d;
                paint.setColor(ord.u0(ord.U6, (krd) this.b));
                oo9 oo9Var = (oo9) this.c;
                float f = 1.0f;
                if (oo9Var != null) {
                    if (!oo9Var.canScrollVertically(1)) {
                        f = 0.0f;
                    }
                    paint.setAlpha((int) (goVar.f(false, f) * 255.0f));
                } else {
                    paint.setAlpha((int) (goVar.f(false, 1.0f) * 255.0f));
                }
                canvas.drawRect(0.0f, 0.0f, getWidth(), an.i1(), paint);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    public vt0(Context context) {
        super(context);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        addView(frameLayout, tzg.r(-1, -2, 1));
        frameLayout.setClipChildren(false);
        setClipChildren(false);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 22.0f);
        textView.setTypeface(an.o());
        textView.setGravity(1);
        addView(textView, tzg.q(-2, -2, 0.0f, 1, 16, 20, 16, 0));
        pj6 pj6Var = new pj6(context, null);
        this.c = pj6Var;
        pj6Var.setTextSize(1, 14.0f);
        pj6Var.setLineSpacing(an.M(2.0f), 1.0f);
        pj6Var.setGravity(1);
        addView(pj6Var, tzg.q(-1, -2, 0.0f, 1, 24, 7, 24, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e = frameLayout2;
        addView(frameLayout2, tzg.r(-1, -2, 1));
        frameLayout2.setClipChildren(false);
    }

    public vt0(Context context, krd krdVar) {
        super(context);
        setPadding(an.M(24.0f), an.M(21.0f), an.M(24.0f), an.M(21.0f));
        setOrientation(1);
        TextView textView = new TextView(context);
        this.b = textView;
        int i = ord.s6;
        qsd.X(textView, i, krdVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setTextAlignment(4);
        addView(textView, tzg.k(0.0f, 0.0f, 0.0f, 19.0f, -1, -2));
        xb xbVar = new xb(context, true, krdVar, (byte) 2);
        this.c = xbVar;
        xbVar.setMinWidth(an.M(200.0f));
        xbVar.i(qo6.M0(2131746281, null), false, true);
        addView(xbVar, tzg.r(-2, 44, 17));
        w8 w8Var = new w8(context, krdVar);
        this.d = w8Var;
        qsd.X(w8Var, i, krdVar);
        w8Var.setText(qo6.M0(2131746267, null));
        w8Var.setTextSize(1, 14.0f);
        w8Var.setTextAlignment(4);
        w8Var.setGravity(17);
        w8Var.setTypeface(an.o());
        addView(w8Var, tzg.t(165, -2, 17, 0, 17, 0, 12));
        z71 z71Var = new z71(krdVar, context, false);
        this.e = z71Var;
        z71Var.setMinWidth(an.M(200.0f));
        addView(z71Var, tzg.r(-2, 44, 17));
    }

    public vt0(Context context, krd krdVar, oo9 oo9Var) {
        super(context);
        this.d = new Paint(1);
        this.e = new go(this);
        this.b = krdVar;
        this.c = oo9Var;
    }
}
