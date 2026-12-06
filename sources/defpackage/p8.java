package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
public final class p8 extends FrameLayout {
    public final g61 a;
    public final View b;
    public final nvb c;
    public final Paint d;
    public boolean e;

    public p8(Context context, nvb nvbVar) {
        super(context);
        this.d = new Paint(1);
        this.c = nvbVar;
        View view = new View(context);
        this.b = view;
        addView(view, n0f.o(-1, -1));
        g61 g61Var = new g61(nvbVar, context, true);
        this.a = g61Var;
        addView(g61Var, n0f.d(-1, 48.0f, 17, 14.0f, 0.0f, 14.0f, 0.0f));
    }

    public final void a(int i, boolean z) {
        this.e = true;
        g61 g61Var = this.a;
        g61Var.k();
        g61Var.setShowZero(true);
        g61Var.setEnabled(true);
        g61Var.c(i, z);
        g61Var.i(fg6.M0(2131753179, null), z, true);
        qwb.h(svb.h5, this.c, this.b);
    }

    public final void b(boolean z) {
        this.a.setLoading(z);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.e) {
            int w0 = svb.w0(svb.a7, this.c);
            Paint paint = this.d;
            paint.setColor(w0);
            paint.setAlpha(255);
            canvas.drawRect(0.0f, 0.0f, getWidth(), 1.0f, paint);
        }
    }

    public void setCloseStyle(boolean z) {
        this.e = false;
        g61 g61Var = this.a;
        g61Var.setShowZero(false);
        g61Var.setEnabled(true);
        g61Var.i(fg6.a0("Close", null, 2131751999, new Object[0]), false, true);
        this.e = z;
    }

    public void setOkStyle(boolean z) {
        String a0;
        this.e = false;
        g61 g61Var = this.a;
        g61Var.setShowZero(false);
        g61Var.setEnabled(true);
        if (z) {
            a0 = fg6.a0("BoostingUseLink", null, 2131753160, new Object[0]);
        } else {
            a0 = fg6.a0("OK", null, 2131747506, new Object[0]);
        }
        g61Var.i(a0, false, true);
    }

    @Override
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }
}
