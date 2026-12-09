package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class ls0 extends LinearLayout {
    public final byte a = 3;
    public final Object b;
    public final View c;
    public final Object d;
    public final Object e;

    public ls0(int i, iwb iwbVar, Context context) {
        super(context);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        d7b d7bVar = new d7b(context, 70, 0);
        frameLayout.addView(d7bVar, k1f.c(-1.0f, -1));
        tw4 tw4Var = new tw4(context, 1, 2);
        this.c = tw4Var;
        jw4 jw4Var = tw4Var.b;
        jw4Var.z = nwb.Uk;
        jw4Var.A = nwb.Vk;
        jw4Var.b();
        tw4Var.setStarParticlesView(d7bVar);
        frameLayout.addView(tw4Var, k1f.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        tw4Var.setPaused(false);
        l7b l7bVar = new l7b(i, iwbVar, context);
        this.d = l7bVar;
        w7f.a(l7bVar);
        l7bVar.setOnClickListener(new lra(this, (byte) 9));
        frameLayout.addView(l7bVar, k1f.d(-2, -2.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, k1f.c(150.0f, -1));
        TextView textView = new TextView(context);
        this.b = textView;
        lu2.s(textView, 1, 20.0f);
        int i2 = nwb.j5;
        lxb.X(textView, i2, iwbVar);
        textView.setGravity(17);
        addView(textView, k1f.t(-2, -2, 1, 0, 2, 0, 0));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        lxb.X(textView2, i2, iwbVar);
        textView2.setGravity(17);
        addView(textView2, k1f.t(-2, -2, 1, 0, 9, 0, 18));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 2:
                gn gnVar = (gn) this.e;
                super.dispatchDraw(canvas);
                Paint paint = (Paint) this.d;
                paint.setColor(nwb.w0(nwb.a7, (iwb) this.b));
                hf9 hf9Var = (hf9) this.c;
                float f = 1.0f;
                if (hf9Var != null) {
                    if (!hf9Var.canScrollVertically(1)) {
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

    public ls0(Context context) {
        super(context);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        addView(frameLayout, k1f.r(-1, -2, 1));
        frameLayout.setClipChildren(false);
        setClipChildren(false);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 22.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(1);
        addView(textView, k1f.q(-2, -2, 0.0f, 1, 16, 20, 16, 0));
        ic6 ic6Var = new ic6(context, null);
        this.c = ic6Var;
        ic6Var.setTextSize(1, 14.0f);
        ic6Var.setLineSpacing(bm.M(2.0f), 1.0f);
        ic6Var.setGravity(1);
        addView(ic6Var, k1f.q(-1, -2, 0.0f, 1, 24, 7, 24, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e = frameLayout2;
        addView(frameLayout2, k1f.r(-1, -2, 1));
        frameLayout2.setClipChildren(false);
    }

    public ls0(Context context, iwb iwbVar) {
        super(context);
        setPadding(bm.M(24.0f), bm.M(21.0f), bm.M(24.0f), bm.M(21.0f));
        setOrientation(1);
        TextView textView = new TextView(context);
        this.b = textView;
        int i = nwb.y6;
        lxb.X(textView, i, iwbVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setTextAlignment(4);
        addView(textView, k1f.k(0.0f, 0.0f, 0.0f, 19.0f, -1, -2));
        xb xbVar = new xb(context, true, iwbVar, (byte) 2);
        this.c = xbVar;
        xbVar.setMinWidth(bm.M(200.0f));
        xbVar.i(kh6.M0(2131746383, null), false, true);
        addView(xbVar, k1f.r(-2, 44, 17));
        v8 v8Var = new v8(context, iwbVar);
        this.d = v8Var;
        lxb.X(v8Var, i, iwbVar);
        v8Var.setText(kh6.M0(2131746369, null));
        v8Var.setTextSize(1, 14.0f);
        v8Var.setTextAlignment(4);
        v8Var.setGravity(17);
        v8Var.setTypeface(bm.o());
        addView(v8Var, k1f.t(165, -2, 17, 0, 17, 0, 12));
        l61 l61Var = new l61(iwbVar, context, false);
        this.e = l61Var;
        l61Var.setMinWidth(bm.M(200.0f));
        addView(l61Var, k1f.r(-2, 44, 17));
    }

    public ls0(Context context, iwb iwbVar, hf9 hf9Var) {
        super(context);
        this.d = new Paint(1);
        this.e = new gn(this);
        this.b = iwbVar;
        this.c = hf9Var;
    }
}
