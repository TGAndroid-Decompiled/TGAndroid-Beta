package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class at0 extends LinearLayout {
    public final byte a = 3;
    public final Object b;
    public final View c;
    public final Object d;
    public final Object e;

    public at0(int i, f6c f6cVar, Context context) {
        super(context);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        lgb lgbVar = new lgb(context, 70, 0);
        frameLayout.addView(lgbVar, zdf.c(-1.0f, -1));
        m15 m15Var = new m15(context, 1, 2);
        this.c = m15Var;
        b15 b15Var = m15Var.b;
        b15Var.z = j6c.Ok;
        b15Var.A = j6c.Pk;
        b15Var.b();
        m15Var.setStarParticlesView(lgbVar);
        frameLayout.addView(m15Var, zdf.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        m15Var.setPaused(false);
        tgb tgbVar = new tgb(i, f6cVar, context);
        this.d = tgbVar;
        nkf.a(tgbVar);
        tgbVar.setOnClickListener(new wya(this, (byte) 11));
        frameLayout.addView(tgbVar, zdf.d(-2, -2.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, zdf.c(150.0f, -1));
        TextView textView = new TextView(context);
        this.b = textView;
        xv2.t(textView, 1, 20.0f);
        int i2 = j6c.d5;
        m7c.X(textView, i2, f6cVar);
        textView.setGravity(17);
        addView(textView, zdf.t(-2, -2, 1, 0, 2, 0, 0));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        m7c.X(textView2, i2, f6cVar);
        textView2.setGravity(17);
        addView(textView2, zdf.t(-2, -2, 1, 0, 9, 0, 18));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 2:
                hn hnVar = (hn) this.e;
                super.dispatchDraw(canvas);
                Paint paint = (Paint) this.d;
                paint.setColor(j6c.u0(j6c.U6, (f6c) this.b));
                bn9 bn9Var = (bn9) this.c;
                float f = 1.0f;
                if (bn9Var != null) {
                    if (!bn9Var.canScrollVertically(1)) {
                        f = 0.0f;
                    }
                    paint.setAlpha((int) (hnVar.e(false, f) * 255.0f));
                } else {
                    paint.setAlpha((int) (hnVar.e(false, 1.0f) * 255.0f));
                }
                canvas.drawRect(0.0f, 0.0f, getWidth(), cm.h1(), paint);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    public at0(Context context) {
        super(context);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        addView(frameLayout, zdf.r(-1, -2, 1));
        frameLayout.setClipChildren(false);
        setClipChildren(false);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 22.0f);
        textView.setTypeface(cm.o());
        textView.setGravity(1);
        addView(textView, zdf.q(-2, -2, 0.0f, 1, 16, 20, 16, 0));
        mi6 mi6Var = new mi6(context, null);
        this.c = mi6Var;
        mi6Var.setTextSize(1, 14.0f);
        mi6Var.setLineSpacing(cm.M(2.0f), 1.0f);
        mi6Var.setGravity(1);
        addView(mi6Var, zdf.q(-1, -2, 0.0f, 1, 24, 7, 24, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e = frameLayout2;
        addView(frameLayout2, zdf.r(-1, -2, 1));
        frameLayout2.setClipChildren(false);
    }

    public at0(Context context, f6c f6cVar) {
        super(context);
        setPadding(cm.M(24.0f), cm.M(21.0f), cm.M(24.0f), cm.M(21.0f));
        setOrientation(1);
        TextView textView = new TextView(context);
        this.b = textView;
        int i = j6c.s6;
        m7c.X(textView, i, f6cVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setTextAlignment(4);
        addView(textView, zdf.k(0.0f, 0.0f, 0.0f, 19.0f, -1, -2));
        xb xbVar = new xb(context, true, f6cVar, (byte) 2);
        this.c = xbVar;
        xbVar.setMinWidth(cm.M(200.0f));
        xbVar.i(on6.M0(2131746323, null), false, true);
        addView(xbVar, zdf.r(-2, 44, 17));
        w8 w8Var = new w8(context, f6cVar);
        this.d = w8Var;
        m7c.X(w8Var, i, f6cVar);
        w8Var.setText(on6.M0(2131746309, null));
        w8Var.setTextSize(1, 14.0f);
        w8Var.setTextAlignment(4);
        w8Var.setGravity(17);
        w8Var.setTypeface(cm.o());
        addView(w8Var, zdf.t(165, -2, 17, 0, 17, 0, 12));
        f71 f71Var = new f71(f6cVar, context, false);
        this.e = f71Var;
        f71Var.setMinWidth(cm.M(200.0f));
        addView(f71Var, zdf.r(-2, 44, 17));
    }

    public at0(Context context, f6c f6cVar, bn9 bn9Var) {
        super(context);
        this.d = new Paint(1);
        this.e = new hn(this);
        this.b = f6cVar;
        this.c = bn9Var;
    }
}
